package com.example.baitap4.controller;

import com.example.baitap4.user.AppUser;
import com.example.baitap4.user.UserRepository;
import java.util.List;
import java.util.Set;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LibraryController {

    private final UserRepository userRepository;

    public LibraryController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to EduLibrary Corp";
    }

    @GetMapping("/books")
    public List<String> books() {
        return List.of("Clean Code", "Spring in Action", "Effective Java");
    }

    @GetMapping("/librarian/books")
    public List<String> librarianBooks() {
        return List.of("Inventory report", "Borrowing report", "Overdue books");
    }

    @GetMapping("/admin/users")
    public List<UserSummary> users() {
        return userRepository.findAll().stream()
            .map(this::toUserSummary)
            .toList();
    }

    private UserSummary toUserSummary(AppUser user) {
        return new UserSummary(user.getId(), user.getUsername(), user.getRoles(), user.isEnabled());
    }

    public record UserSummary(Long id, String username, Set<String> roles, boolean enabled) {
    }
}
