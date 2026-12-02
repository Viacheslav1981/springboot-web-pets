package dev.rukavanov.userspets.model;

import java.util.List;

public record User(
        Long id,
        String name,
        String email,
        int age,
        List<Pet> pets
) {
}
