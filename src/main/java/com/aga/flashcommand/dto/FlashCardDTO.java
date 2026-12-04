package com.aga.flashcommand.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;

public record FlashCardDTO(
    Long id,
    @NotBlank(message = "Title cannot be empty")
    String  title,
    @Valid 
    CommandDTO command,
    String rawCommandString,
    List<String> problemTags
) {

    @AssertTrue(message="Either 'command' or 'rawCommandString must be provided")
    public boolean isCommandProvided() {
        return command != null || (rawCommandString!=null && !rawCommandString.isBlank());
    }
}
