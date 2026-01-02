package com.codingshuttle.projects.lovable_clone.dto.project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProjectRequest(@NotNull @NotBlank String name
) {
}
