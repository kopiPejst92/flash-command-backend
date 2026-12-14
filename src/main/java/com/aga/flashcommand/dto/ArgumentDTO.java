package com.aga.flashcommand.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ArgumentDTO(
    Long id,
    @NotBlank(message = "Argument cannot be empty")
    @Size(max = ArgumentDTO.NAME_MAX_LENGTH, message = "Argument cannot exceed {max} characters")
    String name,
    String description
) {
    public static final int NAME_MAX_LENGTH = 255;
}
