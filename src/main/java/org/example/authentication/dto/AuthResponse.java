package org.example.authentication.dto;

import lombok.*;

@Setter
@Getter
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    // Getters and Setters
    private String token;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private String message;

}