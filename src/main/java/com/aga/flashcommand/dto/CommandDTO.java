package com.aga.flashcommand.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CommandDTO(
    Long id,
    @Size(max=TOOL_MAX_LENGTH, message="Tool cannot exceed {max} character")
    String tool,
    @NotBlank(message="Command syntax cannot be empty")
    @Size(max=SYNTAX_MAX_LENGTH, message="Tool cannot exceed {max} character")
    String syntax,
    // RunModeDTO runModeDTO,
    @NotBlank(message="Command description cannot be empty")
    String description,
    List<@Valid ArgumentDTO> arguments
) {
    public static final int TOOL_MAX_LENGTH = 50;
    public static final int SYNTAX_MAX_LENGTH = 255;

    public CommandDTO {
        tool = (tool == null || tool.isBlank()) ? null : tool.strip();
        //syntax is validated, but this is to make sure that we won't have NullPointerException by stripping
        //null is passed through - it will be rejected by @NotBlank with clear message 400
        syntax = (syntax == null) ? null : syntax.strip();
        
    }
}
