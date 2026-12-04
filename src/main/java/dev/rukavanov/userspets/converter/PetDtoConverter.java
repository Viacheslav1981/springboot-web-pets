package dev.rukavanov.userspets.converter;

import dev.rukavanov.userspets.dto.pets.PetCreateDto;
import dev.rukavanov.userspets.dto.pets.PetResponseDto;
import dev.rukavanov.userspets.dto.pets.PetUpdateDto;
import dev.rukavanov.userspets.dto.users.UserCreateDto;
import dev.rukavanov.userspets.model.Pet;
import dev.rukavanov.userspets.model.User;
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

    public PetCreateDto toPetCreateDto(Pet pet) {
        return new PetCreateDto(pet.name(), pet.userId());
    }

    public PetUpdateDto toPetUpdateDto(Pet pet) {
        return new PetUpdateDto(pet.name());
    }

    public PetResponseDto toPetResponseDto(Pet pet) {
        return new PetResponseDto(
                pet.id(),
                pet.name(),
                pet.userId()
        );
    }
}
