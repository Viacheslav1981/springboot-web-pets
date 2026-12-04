package dev.rukavanov.userspets.service;

import dev.rukavanov.userspets.data.DataStorage;
import dev.rukavanov.userspets.dto.users.UserUpdateDto;
import dev.rukavanov.userspets.model.Pet;
import dev.rukavanov.userspets.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class UserService {

    private final DataStorage dataStorage;
    private Long userId = 0L;

    public UserService(DataStorage dataStorage) {
        this.dataStorage = dataStorage;
    }


    public User createUser(User request) {
        User newUser = new User(++userId, request.getName(), request.getEmail(), request.getAge(), new ArrayList<>());
        dataStorage.getUsers().put(newUser.getId(), newUser);
        return newUser;
    }

    public User getUserById(Long userId) {
        return Optional.ofNullable(dataStorage.getUsers().get(userId))
                .orElseThrow(() -> new NoSuchElementException("User with id " + userId + " does not exist"));
    }

    public User updateUser(Long userId, UserUpdateDto userToUpdate) {
        User user = dataStorage.getUsers().get(userId);
        if (dataStorage.getUsers().get(userId) == null) {
            throw new NoSuchElementException("User with id " + userId + " does not exist");
        }
        User updatedUser = new User(userId, userToUpdate.name(), userToUpdate.email(), userToUpdate.age(), user.getPets());
        dataStorage.getUsers().put(userId, updatedUser);
        return updatedUser;

    }

    public void deleteUserById(Long userId) {
        if (dataStorage.getUsers().get(userId) == null) {
            throw new NoSuchElementException("User with id " + userId + " does not exist");
        }

        for (Pet pet : dataStorage.getUsers().get(userId).getPets()) {
            dataStorage.getPets().remove(pet.id());
        }

        dataStorage.getUsers().remove(userId);
    }

}
