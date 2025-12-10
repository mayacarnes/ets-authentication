package org.example.authentication.dto;

import lombok.*;

@Setter
@Getter
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    // Setters
    // Getters
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private String phoneNumber;

}