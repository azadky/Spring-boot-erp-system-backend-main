package org.kilicmarble.erp.bootstrap;

import org.kilicmarble.erp.domain.user.Permission;
import org.kilicmarble.erp.domain.user.Role;
import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.repository.PermissionRepository;
import org.kilicmarble.erp.repository.RoleRepository;
import org.kilicmarble.erp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class BootstrapData implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;


    private static List<String> roles= List.of("ROLE_ADMIN", "ROLE_USER");
    private static List<String> permissions= List.of(
            "UPDATE_ROLE",
            "EDIT_ROLE_PERMISSION",
            "DELETE_ROLE",
            "CREATE_ROLE",
            "LIST_PERMISSIONS",
            "CREATE_PERMISSON",
            "DELETE_PERMISSION",
            "CREATE_USER",
            "UPDATE_USER",
            "LIST_ALL_USERS",
            "UPDATE_USER",
            "DELETE_USER"
    );
    private final PermissionRepository permissionRepository;

    public BootstrapData(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository, PermissionRepository permissionRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }


    @Override
    public void run(String... args) throws Exception {
        try{

            User user = new User();
            user.setUsername("azad");
            user.setPassword(passwordEncoder.encode("azad"));
            user.setEmail("azad@azad.com");
            user.setFirstName("Azad");
            user.setLastName("Kaya");
            user.setCreatedBy("System");
            user.setRoles(new HashSet<>(roleRepository.findAll()));
        }catch (Exception e){
            e.printStackTrace();
        }


            for (String roleName: roles) {
                if(roleRepository.findByRoleName(roleName).isEmpty()){
                    Role role = new Role();
                    role.setRoleName(roleName);
                    role.setDescription("System tarafından oluşturuldu");
                    roleRepository.save(role);
                }

            }



            for (String permissionName: permissions) {
                if(permissionRepository.findByPermissionName(permissionName).isEmpty()){
                    Permission permission = new Permission();
                    permission.setPermissionName(permissionName);
                    permission.setPath("Path");
                    permission.setMethod("Method");
                    permission.setDescription("System tarafından oluşturuldu");
                    permissionRepository.save(permission);
                }

            }


        Optional<Role> adminRole = roleRepository.findByRoleName("ROLE_ADMIN");
        adminRole.ifPresent(role -> {
            role.setPermissions(
                    new HashSet<>(permissionRepository.findAll())
            );
            roleRepository.save(role);
        }
        );


        Optional<User> newUser = userRepository.findOneByUsername("azad");
        if(newUser.isPresent()){
            newUser.get().setRoles(
                    new HashSet<>(roleRepository.findAll())
            );
            userRepository.save(newUser.get());
        }



//            userRepository.save(user);
//        userRepository.deleteAll(userRepository.findAll());
//        for(int i = 4980; i < 5000; i++){
//            User user = new User();
//            user.setUsername(String.valueOf(i));
//            user.setPassword(passwordEncoder.encode("azad"));
//            user.setEmail(String.valueOf(i)+"@azad.com");
//            user.setFirstName("Azad");
//            user.setLastName("Kaya");
//            user.setCreatedBy("System");
//            user.setRoles(new HashSet<>(roleRepository.findAll()));
//
//            userRepository.save(user);
//        }

    }
}
