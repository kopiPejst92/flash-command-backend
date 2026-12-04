package com.aga.flashcommand.controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aga.flashcommand.dto.FlashCardDTO;
import com.aga.flashcommand.dto.FlashCardResponseDTO;
import com.aga.flashcommand.service.FlashCardService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/flashcard")
public class FlashCardController {
    private final FlashCardService flashCardService;

    public FlashCardController(FlashCardService flashCardService) {
        this.flashCardService = flashCardService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<FlashCardResponseDTO>> getAllFlashCards(){
        List<FlashCardResponseDTO> found = flashCardService.findAllFlashCards();
        return new ResponseEntity<>(found, HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<FlashCardResponseDTO> getFlashCardById(@PathVariable("id") Long id){
        FlashCardResponseDTO flashCard= flashCardService.findFlashCardById(id);
        return new ResponseEntity<>(flashCard, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<FlashCardResponseDTO> addFlashCard(@Valid @RequestBody FlashCardDTO flashCardDTO){
        FlashCardResponseDTO newFlashCard = flashCardService.createFlashCard(flashCardDTO);
        return new ResponseEntity<>(newFlashCard, HttpStatus.CREATED);
    }

    @PutMapping("/update")
    public ResponseEntity<FlashCardResponseDTO> updateFlashCard(@Valid @RequestBody FlashCardDTO flashCardDTO){
        FlashCardResponseDTO updatedFlashCard = flashCardService.updateFlashCard(flashCardDTO);
        return new ResponseEntity<>(updatedFlashCard, HttpStatus.OK);
    }
}
