package com.desh.sec.servcie;

import com.desh.sec.entity.Users;
import com.desh.sec.repository.UserDetailsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminUserInitializer {
    @Bean
    public CommandLineRunner initAdminUser(UserDetailsRepository userDetailsRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Initialize admin user logic here
            if(userDetailsRepository.findByUsername("admin").isEmpty()) {
                Users adminUser = new Users();
                adminUser.setUsername("admin");
                adminUser.setPassword(passwordEncoder.encode("admin123"));
                adminUser.setRole("ROLE_ADMIN");
                userDetailsRepository.save(adminUser);
                System.out.println("Admin user created with username: admin and password: admin123");
            }
        };
    }
}
