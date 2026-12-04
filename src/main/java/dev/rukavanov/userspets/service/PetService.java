package dev.rukavanov.userspets.service;

import dev.rukavanov.userspets.data.DataStorage;
import dev.rukavanov.userspets.dto.pets.PetUpdateDto;
import dev.rukavanov.userspets.model.Pet;
import dev.rukavanov.userspets.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class PetService {
    private final DataStorage dataStorage;
    private Long petId = 0L;
    private final UserService userService;

    public PetService(DataStorage dataStorage, UserService userService) {
        this.dataStorage = dataStorage;
        this.userService = userService;
    }

    public Pet createPet(Pet pet) {
        Pet newPet = new Pet(++petId, pet.name(), pet.userId());
        dataStorage.getPets().put(petId, newPet);
        User owner = userService.getUserById(pet.userId());
        owner.getPets().add(newPet);
        return newPet;
    }

    public Pet getPetById(Long petId) {
        return Optional.ofNullable(dataStorage.getPets().get(petId))
                .orElseThrow(() -> new NoSuchElementException("Pet with id " + petId + " does not exist"));
    }

    public Pet updatePet(Long petId, PetUpdateDto petUpdateDto) {
        Pet pet = getPetById(petId);
        if (dataStorage.getPets().get(petId) == null) {
            throw new NoSuchElementException("Pet with id " + petId + " does not exist");
        }
        Pet updatedPet = new Pet(petId, petUpdateDto.name(), pet.userId());
        dataStorage.getPets().put(petId, updatedPet);
        User owner = userService.getUserById(pet.userId());
        owner.getPets().remove(pet);
        owner.getPets().add(updatedPet);
        return updatedPet;
    }

    public void deletePet(Long petId) {
        Pet pet = getPetById(petId);
        if (dataStorage.getPets().get(petId) == null) {
            throw new NoSuchElementException("Pet with id " + petId + " does not exist");
        }
        dataStorage.getPets().remove(petId);
        User owner = userService.getUserById(pet.userId());
        owner.getPets().remove(pet);

    }

}
