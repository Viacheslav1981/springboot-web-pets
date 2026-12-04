package dev.rukavanov.userspets.data;

import dev.rukavanov.userspets.model.Pet;
import dev.rukavanov.userspets.model.User;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;

@Repository
public class DataStorage {
    private Map<Long, User> users = new HashMap<>();
    private Map<Long, Pet> pets = new HashMap<>();

    public Map<Long, User> getUsers() {
        return users;
    }

    public void setUsers(Map<Long, User> users) {
        this.users = users;
    }

    public Map<Long, Pet> getPets() {
        return pets;
    }

    public void setPets(Map<Long, Pet> pets) {
        this.pets = pets;
    }
}
