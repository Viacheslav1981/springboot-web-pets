package dev.rukavanov.userspets.model;

public record Pet(
        Long id,
        String name,
        Long userId
) {
}
