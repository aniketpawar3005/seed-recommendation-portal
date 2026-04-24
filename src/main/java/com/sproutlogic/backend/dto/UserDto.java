package com.sproutlogic.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^a-zA-Z\\d\\s]).{8,}$", 
             message = "Password must be at least 8 characters long and contain uppercase, lowercase, number, and special character (e.g. Farmer@123)")
    private String password;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+[1-9]\\d{9,14}$", message = "Phone number must be in E.164 format (starts with + and country code, 10–15 digits total)")
    private String phone;

    @NotBlank(message = "Role is required")
    private String role;

    private String location;
    private String soilType;
    private String farmDetails;
}
