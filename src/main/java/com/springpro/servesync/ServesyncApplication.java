package com.springpro.servesync;

import com.springpro.servesync.model.Role;
import com.springpro.servesync.model.User;
import com.springpro.servesync.repository.RoleRepository;
import com.springpro.servesync.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@SpringBootApplication
public class ServesyncApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServesyncApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(RoleRepository roleRepo,
                               UserRepository userRepo,
                               PasswordEncoder passwordEncoder) {

        return args -> {

            // 1. Create Required Roles
            String[] roles = {
                    "ROLE_ADMIN",
                    "ROLE_VOLUNTEER",
                    "ROLE_NGO",
                    "ROLE_ORGANIZER",
                    "ROLE_DONOR"
            };

            for (String r : roles) {
                if (roleRepo.findByName(r).isEmpty()) {
                    Role role = new Role();
                    role.setName(r);
                    roleRepo.save(role);
                    System.out.println("Created role: " + r);
                }
            }

            // 2. Create a Default Admin User (only once)
            if (userRepo.findByUsername("admin").isEmpty()) {

                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setFullName("ServeSync Administrator");
                admin.setEmail("admin@servesync.com");
                admin.setEnabled(true);

                // Admin role
                Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                        .orElseThrow(() -> new RuntimeException("ROLE_ADMIN not found"));

                admin.setRoles(Set.of(adminRole));

                userRepo.save(admin);

                System.out.println("Default ADMIN user created: username=admin, password=admin123");
            }
        };
    }
}
