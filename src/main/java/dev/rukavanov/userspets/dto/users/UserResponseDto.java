package dev.rukavanov.userspets.dto.users;

import dev.rukavanov.userspets.dto.pets.PetResponseDto;
import dev.rukavanov.userspets.model.Pet;

import java.util.List;

public record UserResponseDto(
        Long id,
        String name,
        String email,
        Integer age,
        List<PetResponseDto> pets
) {
}
