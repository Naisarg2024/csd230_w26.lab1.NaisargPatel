package csd230.lab1.controllers;

import csd230.lab1.entities.UserEntity;
import csd230.lab1.repositories.UserEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "User REST API", description = "JSON API for managing users")
@RestController
@RequestMapping("/api/rest/users")
@CrossOrigin(origins = "*")
public class UserRestController {

    private final UserEntityRepository userRepository;

    public UserRestController(UserEntityRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Operation(summary = "Get all users as JSON")
    @ApiResponse(responseCode = "200", description = "Users retrieved successfully")
    @GetMapping
    public List<UserEntity> all() {
        return userRepository.findAll();
    }

    @Operation(summary = "Get a single user by ID")
    @ApiResponse(responseCode = "200", description = "User found and returned")
    @ApiResponse(responseCode = "404", description = "User not found")
    @GetMapping("/{id}")
    public UserEntity getUser(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Operation(summary = "Create a new user")
    @ApiResponse(responseCode = "200", description = "User created successfully")
    @PostMapping
    public UserEntity newUser(@RequestBody UserEntity newUser) {
        return userRepository.save(newUser);
    }

    @Operation(summary = "Update a user")
    @ApiResponse(responseCode = "200", description = "User updated successfully")
    @ApiResponse(responseCode = "404", description = "User not found")
    @PutMapping("/{id}")
    public UserEntity replaceUser(@RequestBody UserEntity newUser, @PathVariable Long id) {
        return userRepository.findById(id)
                .map(u -> {
                    try {
                        u.getClass().getMethod("setUsername", String.class)
                                .invoke(u, newUser.getClass().getMethod("getUsername").invoke(newUser));
                    } catch (Exception ignored) {}

                    try {
                        u.getClass().getMethod("setEmail", String.class)
                                .invoke(u, newUser.getClass().getMethod("getEmail").invoke(newUser));
                    } catch (Exception ignored) {}

                    try {
                        u.getClass().getMethod("setPassword", String.class)
                                .invoke(u, newUser.getClass().getMethod("getPassword").invoke(newUser));
                    } catch (Exception ignored) {}

                    return userRepository.save(u);
                })
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Operation(summary = "Delete a user")
    @ApiResponse(responseCode = "200", description = "User deleted successfully")
    @ApiResponse(responseCode = "404", description = "User not found")
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        userRepository.delete(user);
    }
}