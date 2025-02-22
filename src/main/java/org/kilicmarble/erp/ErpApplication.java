package org.kilicmarble.erp;

import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.repository.RoleRepository;
import org.kilicmarble.erp.repository.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ErpApplication {


    public static void main(String[] args) {
		SpringApplication.run(ErpApplication.class, args);

	}

}
