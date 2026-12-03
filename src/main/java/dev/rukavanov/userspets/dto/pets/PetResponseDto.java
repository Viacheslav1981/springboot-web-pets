package dev.rukavanov.userspets.dto.pets;

public record PetResponseDto(
        Long id,
        String name,
        Long userId
) {
}
