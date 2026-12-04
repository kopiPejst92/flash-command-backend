package com.aga.flashcommand.service.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.aga.flashcommand.dto.ArgumentDTO;
import com.aga.flashcommand.dto.CommandDTO;

@Component
public class CLICommandParser implements CommandParser{

    private static final Pattern CLI_PATTERN = Pattern.compile("^[a-zA-Z0-9_-]+(\\s+.*)?$");
    private static final Pattern SUBCOMMAND_PATTERN = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]*$");

    @Override
    public boolean supports(String rawSyntax) {
        if (rawSyntax == null || rawSyntax.isBlank()) {
            return false;
        }

        return CLI_PATTERN.matcher(rawSyntax.trim()).matches();
    }

    @Override
    public CommandDTO parse(String rawSyntax) {
        String[] tokens= rawSyntax.trim().split("\\s+");
        
        boolean hasTool = tokens.length > 1 && SUBCOMMAND_PATTERN.matcher(tokens[1]).matches();
        
        String tool = hasTool ? tokens[0] : null;
        String syntax = hasTool ? tokens[1] : tokens[0];

        List<ArgumentDTO> argumentDTOs = Arrays.stream(tokens)
                .skip(hasTool ? 2 : 1)
                .map(token-> new ArgumentDTO(null, token, "Parsed argument"))
                .toList();
        
        return new CommandDTO(null, tool, syntax, "Parsed CLI command", argumentDTOs);
    }
}
