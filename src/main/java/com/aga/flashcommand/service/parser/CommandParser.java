package com.aga.flashcommand.service.parser;

import com.aga.flashcommand.dto.CommandDTO;

//Strategy interface
public interface CommandParser {
    boolean supports(String rawSyntax);
    CommandDTO parse(String rawSyntax);
}
