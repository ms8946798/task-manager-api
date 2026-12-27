package com.mohan.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequest(
        @NotBlank(message = "Username is required") String username,
        @NotBlank(message = "Password is required") @Size(min = 6, max = 72, message = "Password must be 6-72 characters") String password) {
}
