package com.example.baitap4.bootstrap;

import com.example.baitap4.user.AppUser;
import com.example.baitap4.user.UserRepository;
import java.util.Set;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        userRepository.save(createUser("user", "password", Set.of("USER")));
        userRepository.save(createUser("librarian", "password", Set.of("USER", "LIBRARIAN")));
        userRepository.save(createUser("admin", "password", Set.of("USER", "LIBRARIAN", "ADMIN")));
    }

    private AppUser createUser(String username, String rawPassword, Set<String> roles) {
        AppUser user = new AppUser();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRoles(roles);
        user.setEnabled(true);
        return user;
    }
}
