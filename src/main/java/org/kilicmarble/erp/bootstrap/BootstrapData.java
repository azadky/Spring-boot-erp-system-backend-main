package org.kilicmarble.erp.bootstrap;

import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.repository.RoleRepository;
import org.kilicmarble.erp.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.UUID;

@Component
public class BootstrapData implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public BootstrapData(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }


    @Override
    public void run(String... args) throws Exception {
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
