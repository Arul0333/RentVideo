package com.example.rentvideo.dto;

import com.example.rentvideo.model.Role;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RegisterRequest {
    @Email @NotBlank private String email;
    @NotBlank @Size(min = 6) private String password;
    @NotBlank private String firstName;
    @NotBlank private String lastName;
    private Role role; // optional, defaults to CUSTOMER
}
