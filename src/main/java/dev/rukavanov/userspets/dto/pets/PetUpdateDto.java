package dev.rukavanov.userspets.dto.pets;

import jakarta.validation.constraints.NotBlank;

public record PetUpdateDto(
        @NotBlank String name
) {
}
