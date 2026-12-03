package dev.rukavanov.userspets.model;

import dev.rukavanov.userspets.dto.pets.PetResponseDto;

import java.util.List;

public record User(
        Long id,
        String name,
        String email,
        Integer age,
        List<Pet> pets
) {
}
