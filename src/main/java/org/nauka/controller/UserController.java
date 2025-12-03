package org.nauka.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.nauka.model.dao.User;
import org.nauka.model.dto.RegistrationRequest;
import org.nauka.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/api")
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> addUser(@RequestBody @Valid RegistrationRequest request) {
        try {
            userService.addNewUserToDb(request);
            return ResponseEntity.ok("User registered successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Pobranie użytkownika po ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

