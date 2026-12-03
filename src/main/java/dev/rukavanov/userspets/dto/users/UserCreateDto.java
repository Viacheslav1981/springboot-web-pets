package dev.rukavanov.userspets.dto.users;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record UserCreateDto(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotNull @PositiveOrZero Integer age
) {
}
