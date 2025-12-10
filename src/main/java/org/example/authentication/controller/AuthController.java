package org.example.authentication.controller;

import org.example.authentication.dto.AuthRequest;
import org.example.authentication.dto.AuthResponse;
import org.example.authentication.dto.RegisterRequest;
import org.example.authentication.dto.UserResponse;
import org.example.authentication.model.User;
import org.example.authentication.service.AuthService;
import org.example.authentication.service.UserService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    public AuthController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    @Operation(summary = "Get current user", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<UserResponse> getCurrentUser(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(userService.getUserResponse(user));
    }

    @PutMapping("/profile")
    @Operation(summary = "Update user profile", security = @SecurityRequirement(name = "Bearer Authentication"))
    public ResponseEntity<UserResponse> updateProfile(
            @AuthenticationPrincipal User user,
            @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok(userService.updateProfile(user, request));
    }

    @GetMapping("/users/{id}")
    @Operation(summary = "Get user by ID", security = @SecurityRequirement(name = "Bearer Authentication"))
    @PreAuthorize("hasAnyRole('ADMIN', 'ORGANIZER') or (hasRole('ATTENDEE') and authentication.principal.id == #id)")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id, @AuthenticationPrincipal User currentUser) {
        // Additional check: Attendees can only view their own profile
        if (currentUser.getRole() == User.Role.ATTENDEE && !currentUser.getId().equals(id)) {
            throw new org.springframework.security.access.AccessDeniedException("Access denied");
        }
        User user = userService.getUserById(id);
        return ResponseEntity.ok(userService.getUserResponse(user));
    }

    @GetMapping("/users")
    @Operation(summary = "Get all users", security = @SecurityRequirement(name = "Bearer Authentication"))
    @PreAuthorize("hasAnyRole('ADMIN', 'ORGANIZER')")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers().stream()
                .map(userService::getUserResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }
}