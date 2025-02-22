package org.kilicmarble.erp.services;

import org.kilicmarble.erp.domain.user.Role;
import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.dto.request.UserDto;
import org.kilicmarble.erp.enums.UploadDirectoryType;
import org.kilicmarble.erp.repository.RoleRepository;
import org.kilicmarble.erp.repository.UserRepository;
import org.kilicmarble.erp.security.SecurityUtils;
import org.kilicmarble.erp.services.error.InvalidPasswordException;
import org.kilicmarble.erp.services.mapper.UserMapper;
import org.kilicmarble.erp.utils.FileSaver;
import org.kilicmarble.erp.utils.FileSystem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final FileSaver fileSaver;
    private final UserMapper userMapper;
    private final FileSystem fileSystem;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository, FileSaver fileSaver, UserMapper userMapper, FileSystem fileSystem) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.fileSaver = fileSaver;
        this.userMapper = userMapper;
        this.fileSystem = fileSystem;
    }


    public UserDto createUser(UserDto userDto) {
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setEmail(userDto.getEmail());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setPhone(userDto.getPhone());
        user.setActivated(true);

        if(userDto.getRoles() != null){
            Set<Role> roles = userDto
                    .getRoles()
                    .stream()
                    .map(roleRepository::findByRoleName)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .collect(Collectors.toSet());
            user.setRoles(roles);
        }

        userRepository.save(user);
        LOG.info("User created: {}", user);
        return new UserDto(user);
    }


    @Transactional(readOnly = true)
    public Optional<User> getUserWithAuthorities() {
        return SecurityUtils.getCurrentUserLogin()
                .flatMap(userRepository::findOneWithRolesByUsername);
    }

    @Transactional
    public void changePassword(String currentPassword, String newPassword) throws InvalidPasswordException{
        SecurityUtils.getCurrentUserLogin()
                .flatMap(userRepository::findOneByUsername)
                .ifPresent(user -> {
                    String currentEncodedPassword = user.getPassword();
                    if(!passwordEncoder.matches(currentPassword, currentEncodedPassword)) {
                        throw new InvalidPasswordException();
                    }
                    String encodedNewPassword = passwordEncoder.encode(newPassword);
                    user.setPassword(encodedNewPassword);
                    userRepository.save(user);
                    LOG.info("User password changed: {}", user);
                });
    }

    @Transactional
    public UserDto updateAccount(UserDto userDto, MultipartFile image) throws IOException {
        Optional<String> usernameOpt = SecurityUtils.getCurrentUserLogin();

        if (usernameOpt.isPresent()) {
            Optional<User> userOpt = userRepository.findOneByUsername(usernameOpt.get());

            if (userOpt.isPresent()) {
                User user = userOpt.get();

                if (image != null) {
                    String existingImageName = user.getImageUrl();
                    String newImageName = fileSaver.saveFile(image);
                    user.setImageUrl(newImageName);

                    if (existingImageName != null) {
                        try {
                            fileSystem.deleteFile(UploadDirectoryType.IMAGE, existingImageName);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }

                user.setUsername(userDto.getUsername());
                user.setEmail(userDto.getEmail());
                user.setFirstName(userDto.getFirstName());
                user.setLastName(userDto.getLastName());
                user.setPhone(userDto.getPhone());
                user.setLangKey(userDto.getLangKey());

                userRepository.save(user);

                return userMapper.userToUserDto(user);
            }
        }

        throw new RuntimeException("User not found or authentication failed");
    }

    @Transactional(readOnly = true)
    public Page<UserDto> getAllManagedUsers(Pageable pageable, String search) {
        return userRepository.findAllBySearch(pageable, search).map(UserDto::new);
    }

    @Transactional
    public void toggleUserActivation(Long id) {
        userRepository.findById(id)
                .ifPresent(user -> {
                    user.setActivated(!user.isActivated());
                    userRepository.save(user);
                });
    }

    @Transactional
    public void deleteUserById(Long id) {
        userRepository.findById(id)
                .ifPresent(userRepository::delete);
    }

    public Optional<UserDto> updateUser(Long userId, UserDto userDto) {
        return Optional.of(userRepository.findById(userId)
                .map(user -> {
                    user.setUsername(userDto.getUsername());
                    user.setEmail(userDto.getEmail());
                    user.setFirstName(userDto.getFirstName());
                    user.setLastName(userDto.getLastName());
                    user.setPhone(userDto.getPhone());

                    Set<Role> roles = userDto.getRoles()
                            .stream().map(roleRepository::findByRoleName)
                            .flatMap(Optional::stream)
                            .collect(Collectors.toSet());
                    user.setRoles(roles);
                    return userRepository.save(user);
                })
                .map(UserDto::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found or authentication failed")));
    }
}
