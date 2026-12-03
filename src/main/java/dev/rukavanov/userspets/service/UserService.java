package dev.rukavanov.userspets.service;

import dev.rukavanov.userspets.dto.users.UserCreateDto;
import dev.rukavanov.userspets.dto.users.UserUpdateDto;
import dev.rukavanov.userspets.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class UserService {

    private Long userId = 0L;
    private Map<Long, User> users = new HashMap<>();

    public User createUser(User request) {
        User newUser = new User(++userId, request.name(), request.email(), request.age(), List.of());
        users.put(userId, newUser);
        return newUser;
    }

    public User getUserById(Long userId) {
        return users.get(userId);
    }

    public User updateUser(Long userId, UserUpdateDto userToUpdate) {
        User user = users.get(userId);
        if (users.get(userId) == null) {
            throw new NoSuchElementException("User " + userId + " not found");
        }
        User updatedUser = new User(userId, userToUpdate.name(), userToUpdate.email(), userToUpdate.age(), user.pets());
        users.put(userId, updatedUser);
        return updatedUser;

    }

}
