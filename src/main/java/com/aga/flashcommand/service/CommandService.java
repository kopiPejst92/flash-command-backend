package com.aga.flashcommand.service;


import java.util.Set;

import org.springframework.stereotype.Service;

import com.aga.flashcommand.dto.CommandDTO;
import com.aga.flashcommand.mapper.CommandMapper;
import com.aga.flashcommand.model.Command;
import com.aga.flashcommand.repo.CommandRepository;
import com.aga.flashcommand.service.parser.MasterCommandParser;

import jakarta.transaction.Transactional;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;

@Service
public class CommandService{
    private final CommandRepository commandRepository;
    private final CommandMapper commandMapper;
    private final MasterCommandParser commandParser;
    private final Validator validator;

    public CommandService(CommandRepository commandRepository, CommandMapper commandMapper, MasterCommandParser commandParser, Validator validator){
        this.commandRepository=commandRepository;
        this.commandMapper=commandMapper;
        this.commandParser=commandParser;
        this.validator=validator;
    }

    @Transactional
    public Command getOrCreateCommand(String rawSyntax, CommandDTO commandDTO){
        CommandDTO dto = (rawSyntax != null && !rawSyntax.isBlank())
                ? commandParser.parse(rawSyntax)
                : commandDTO;
        if (dto == null) {
            throw new IllegalArgumentException("There is no command found");
        }

        Set<ConstraintViolation<CommandDTO>> violations = validator.validate(dto);
        if(!violations.isEmpty()){
            throw new ConstraintViolationException(violations);
        }

        return commandRepository.findByToolAndSyntax(dto.tool(), dto.syntax())
                .orElseGet(() -> commandRepository.save(commandMapper.toEntity(dto)));
    }
}
