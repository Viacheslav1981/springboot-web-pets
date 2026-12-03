package dev.rukavanov.userspets.dto.pets;

import jakarta.validation.constraints.NotBlank;

public record PetCreateDto(
        @NotBlank String name,
        @NotBlank Long userId

) {
}
