package com.manitech.calendar.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserDto {
    @Email
    @NotBlank
    private String email;

    private String name;

    @NotBlank
    private String password;
}
