package dev.rukavanov.userspets.converter;

import dev.rukavanov.userspets.dto.pets.PetCreateDto;
import dev.rukavanov.userspets.dto.pets.PetResponseDto;
import dev.rukavanov.userspets.model.Pet;
import org.springframework.stereotype.Component;

@Component
public class PetDtoConverter {

    public Pet toPet(PetCreateDto pet) {
        return new Pet(
                null,
                pet.name(),
                pet.userId()
        );
    }

    public PetResponseDto toPetResponseDto(Pet pet) {
        return new PetResponseDto(
                pet.id(),
                pet.name(),
                pet.userId()
        );
    }
}
