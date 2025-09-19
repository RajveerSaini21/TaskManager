package com.example.taskmanager.init;

import com.example.taskmanager.model.Role;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.RoleRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (roleRepository.findByName(Role.ERole.ROLE_USER).isEmpty()) {
            roleRepository.save(Role.builder().name(Role.ERole.ROLE_USER).build());
        }
        if (roleRepository.findByName(Role.ERole.ROLE_ADMIN).isEmpty()) {
            roleRepository.save(Role.builder().name(Role.ERole.ROLE_ADMIN).build());
        }

        if (userRepository.findByUsername("admin").isEmpty()) {
            var adminRole = roleRepository.findByName(Role.ERole.ROLE_ADMIN).orElseThrow();
            var user = User.builder()
                    .username("admin")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("adminpass"))
                    .roles(new HashSet<>(java.util.List.of(adminRole)))
                    .build();
            userRepository.save(user);
        }
    }
}
