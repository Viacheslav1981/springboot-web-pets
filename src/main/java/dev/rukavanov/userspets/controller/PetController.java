package dev.rukavanov.userspets.controller;

import dev.rukavanov.userspets.converter.PetDtoConverter;
import dev.rukavanov.userspets.dto.pets.PetCreateDto;
import dev.rukavanov.userspets.dto.pets.PetResponseDto;
import dev.rukavanov.userspets.dto.pets.PetUpdateDto;
import dev.rukavanov.userspets.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pets")
public class PetController {
    private final PetService petService;
    private final PetDtoConverter petDtoConverter;

    public PetController(PetService petService, PetDtoConverter petDtoConverter) {
        this.petService = petService;
        this.petDtoConverter = petDtoConverter;
    }

    @PostMapping
    public ResponseEntity<PetResponseDto> createPet(
            @RequestBody @Valid PetCreateDto petCreateDto) {
        var savedPet = petService.createPet(petDtoConverter.toPet(petCreateDto));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(petDtoConverter.toPetResponseDto(savedPet));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetResponseDto> getPet(@PathVariable Long id) {
        var pet = petService.getPetById(id);
        return ResponseEntity.ok(petDtoConverter.toPetResponseDto(pet));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetResponseDto> updatePet(@PathVariable Long id,
                                                  @RequestBody @Valid PetUpdateDto petUpdateDto) {
        var updatedPet = petService.updatePet(id, petUpdateDto);
        return ResponseEntity.ok(petDtoConverter.toPetResponseDto(updatedPet));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id) {
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }

}
