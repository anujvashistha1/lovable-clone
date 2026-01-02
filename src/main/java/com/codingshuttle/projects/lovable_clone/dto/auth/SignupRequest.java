package com.codingshuttle.projects.lovable_clone.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SignupRequest(
       @Email @NotNull String username,
        @Size (min=4) String name,
        @Size(min = 4)String password
) {
}
