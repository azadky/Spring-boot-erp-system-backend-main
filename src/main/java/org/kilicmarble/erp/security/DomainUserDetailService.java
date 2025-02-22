package org.kilicmarble.erp.security;

import java.util.*;
import org.hibernate.validator.internal.constraintvalidators.hv.EmailValidator;
import org.kilicmarble.erp.domain.user.Permission;
import org.kilicmarble.erp.domain.user.Role;
import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.repository.PermissionRepository;
import org.kilicmarble.erp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Authenticate a user from the database.
 */
@Component("userDetailsService")
public class DomainUserDetailService implements UserDetailsService {

    private static final Logger LOG = LoggerFactory.getLogger(DomainUserDetailService.class);

    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;

    public DomainUserDetailService(UserRepository userRepository, PermissionRepository permissionRepository) {
        this.userRepository = userRepository;
        this.permissionRepository = permissionRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(final String login) {
        LOG.debug("Authenticating {}", login);

        if (new EmailValidator().isValid(login, null)) {
            return userRepository
                    .findOneWithRolesByUsername(login)
                    .map(user -> createSpringSecurityUser(login, user))
                    .orElseThrow(() -> new UsernameNotFoundException("User with email " + login + " was not found in the database"));
        }

        String lowercaseLogin = login.toLowerCase(Locale.ENGLISH);
        return userRepository
                .findOneWithRolesByUsername(lowercaseLogin)
                .map(user -> createSpringSecurityUser(lowercaseLogin, user))
                .orElseThrow(() -> new UsernameNotFoundException("User " + lowercaseLogin + " was not found in the database"));
    }

    private org.springframework.security.core.userdetails.User createSpringSecurityUser(String lowercaseLogin, User user) {
        List<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>();

        Set<Role> roles = user.getRoles();

        boolean isAdmin = roles.stream().anyMatch(role -> role.getRoleName().equals("ROLE_ADMIN"));

        if (isAdmin) {
            List<Permission> permissions = permissionRepository.findAll();
            for (Permission permission : permissions) {
                grantedAuthorities.add(new SimpleGrantedAuthority(permission.getPermissionName()));
            }
            grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
        } else {
            grantedAuthorities.addAll(
                    roles.stream()
                            .flatMap(role -> role.getPermissions().stream())
                            .map(permission -> new SimpleGrantedAuthority(permission.getPermissionName()))
                            .toList()
            );
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(), user.getPassword(), grantedAuthorities
        );
    }

}
