package com.example.Moviebooking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserDto {

    private Long id;
    private String username;
    private String fullName;
    private String email;
    private String password; // only for registration
    private String role;

}