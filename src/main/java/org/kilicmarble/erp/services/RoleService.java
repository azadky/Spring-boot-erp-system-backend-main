package org.kilicmarble.erp.services;

import jakarta.validation.Valid;
import org.kilicmarble.erp.domain.user.Permission;
import org.kilicmarble.erp.domain.user.Role;
import org.kilicmarble.erp.dto.request.CreateRoleDTO;
import org.kilicmarble.erp.dto.response.RoleDTO;
import org.kilicmarble.erp.repository.PermissionRepository;
import org.kilicmarble.erp.repository.RoleRepository;
import org.kilicmarble.erp.repository.UserRepository;
import org.kilicmarble.erp.web.rest.errors.RoleNameAlreadyUsedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.management.relation.RoleNotFoundException;
import java.util.*;

@Service
public class RoleService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;

    public RoleService(RoleRepository roleRepository, UserRepository userRepository, PermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.permissionRepository = permissionRepository;
    }

    @Transactional
    public List<RoleDTO> getAllRolesWithPermissions(){
         List<Role> roles = roleRepository.findAll();

         return roles.stream().map(role -> {
                     RoleDTO roleDTO = new RoleDTO(role);
                     Set<Permission> permissions = role.getPermissions();
                     permissions.forEach(permission -> {
                         if(permission != null)
                            roleDTO.addPermission(permission.getPermissionName(), permission.getDescription());
                     });
                     return roleDTO;
                 }).toList();

    }

    @Transactional
    public void createRole(@Valid CreateRoleDTO roleDTO) {
        roleRepository.findByRoleName(roleDTO.getRoleName())
                .ifPresent(role -> {
                    throw new RoleNameAlreadyUsedException();
                });
        Role role = new Role();
        role.setRoleName(roleDTO.getRoleName());
        role.setDescription(roleDTO.getDescription());
        roleDTO.getPermissions().forEach(permission -> {
            Permission p = permissionRepository.findByPermissionName(permission.getValue())
                                .orElseThrow();
            role.addPermission(p);
        });
        roleRepository.save(role);
    }

    @Transactional(readOnly = true)
    public RoleDTO getRoleById(Long id){
        Role role = roleRepository.findById(id).orElseThrow();
        return new RoleDTO(role);
    }

    @Transactional(readOnly = true)
    public RoleDTO getRoleByRoleName(String roleName){
        Role role = roleRepository.findByRoleName(roleName).orElseThrow();
        return new RoleDTO(role);
    }

    public void deleteRoleById(Long roleId) {
        roleRepository.findById(roleId)
                .ifPresent(roleRepository::delete);
    }

    @Transactional
    public RoleDTO updateRole(@Valid RoleDTO roleDTO) {
        Role role = roleRepository.findById(roleDTO.getId()).orElseThrow();
        role.setRoleName(roleDTO.getRoleName());
        role.setDescription(roleDTO.getDescription());

        for(Map.Entry<String, String> entry : roleDTO.getPermissions().entrySet()){
            Optional<Permission> permission = permissionRepository.findByPermissionName(entry.getKey());
            role.addPermission(permission.orElseThrow());
        }
        roleRepository.save(role);
        return new RoleDTO(role);
    }

    @Transactional
    public void toggleRolePermission(String permissionName, String roleName) throws RoleNotFoundException {
        Optional<Role> role = roleRepository.findByRoleName(roleName);
        if(role.isEmpty()){
            throw new RoleNotFoundException(String.format("Role %s ismi ile bulunamadı.", roleName));
        }
        Permission p = permissionRepository.findByPermissionName(permissionName).orElseThrow();
        Role r = role.get();
        boolean hasPermission = checkRolePermission(p, role.get());
        if(hasPermission){
            role.get().getPermissions().remove(p);
        }else{
            r.addPermission(
                    p
            );
            p.addRole(r);

        }
        permissionRepository.save(p);
        roleRepository.save(r);
    }

    public boolean checkRolePermission(Permission permission, Role role) throws RoleNotFoundException {
        return role.getPermissions().stream().anyMatch(permission::equals);
    }
}
