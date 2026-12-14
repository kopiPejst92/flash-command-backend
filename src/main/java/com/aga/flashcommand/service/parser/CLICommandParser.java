package com.aga.flashcommand.service.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

import com.aga.flashcommand.dto.ArgumentDTO;
import com.aga.flashcommand.dto.CommandDTO;

@Component
public class CLICommandParser implements CommandParser{

    private static final Pattern CLI_PATTERN = Pattern.compile("^[a-zA-Z0-9_-]+(\\s+.*)?$");
    private static final Pattern SUBCOMMAND_PATTERN = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_-]*$");

    //to let "with text" through
    private static final Pattern TOKEN_PATTERN = Pattern.compile("(?:[^\\s\"']+|\"[^\"]*\"|'[^']*')+");

    @Override
    public boolean supports(String rawSyntax) {
        if (rawSyntax == null || rawSyntax.isBlank()) {
            return false;
        }

        return CLI_PATTERN.matcher(rawSyntax.trim()).matches();
    }

    @Override
    public CommandDTO parse(String rawSyntax) {
        List<String> tokens= tokenize(rawSyntax.trim());
        
        boolean hasTool = tokens.size() > 1 && SUBCOMMAND_PATTERN.matcher(tokens.get(1)).matches();
        
        String tool = hasTool ? tokens.get(0) : null;
        String syntax = hasTool ? tokens.get(1) : tokens.get(0);

        List<ArgumentDTO> argumentDTOs = tokens.stream()
                .skip(hasTool ? 2 : 1)
                .map(token-> new ArgumentDTO(null, token, "Parsed argument"))
                .toList();
        
        return new CommandDTO(null, tool, syntax, "Parsed CLI command", argumentDTOs);
    }

    private static List<String> tokenize(String input) {
       List<String> tokens=new ArrayList<>();
        Matcher matcher = TOKEN_PATTERN.matcher(input);
        int lastEnd=0;
        
        while(matcher.find()){
            ensureOnlyWhitespace(input, lastEnd, matcher.start());
            tokens.add(matcher.group());
            lastEnd = matcher.end();
        }

        return tokens;
    }

    private static void ensureOnlyWhitespace(String input, int from, int to) {
        if(!input.substring(from, to).isBlank()) {
            throw new IllegalArgumentException("Unclosed quote in command: " + input);
        }
    }
}
