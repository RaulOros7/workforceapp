package com.workforceapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmployeeRequestDTO {

    @NotBlank(message = "Numele nu poate fi gol.")
    private String fullName;
    @Email
    @NotBlank
    private String email;
    @NotBlank
    private String role;
}
