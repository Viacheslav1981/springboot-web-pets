package dev.rukavanov.userspets;

import dev.rukavanov.userspets.dto.pets.PetCreateDto;
import dev.rukavanov.userspets.dto.pets.PetResponseDto;
import dev.rukavanov.userspets.dto.pets.PetUpdateDto;
import dev.rukavanov.userspets.dto.users.UserCreateDto;
import dev.rukavanov.userspets.dto.users.UserResponseDto;
import dev.rukavanov.userspets.model.User;
import dev.rukavanov.userspets.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class UsersPetsApplicationTests {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JsonMapper mapper = new JsonMapper();

    @Autowired
    private UserService userService;

    @Test
    void createAndGetByIdUserTest() throws Exception {
        var request = new UserCreateDto("Slava", "slava@mail.ru", 45);
        var response = mockMvc.perform(post("/users")
                        .contentType(APPLICATION_JSON)
                        .content(mapper.writeValueAsString(request)))
                .andExpect(status()
                        .isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        var user = mapper.readValue(response, UserResponseDto.class);
        Assertions.assertNotNull(user.id());
        Assertions.assertEquals(user.name(), request.name());
        Assertions.assertEquals(user.email(), request.email());
        mockMvc.perform(get("/users/" + user.id()))
                .andExpect(status().isOk());

    }

    @Test
    void createAndDeletePetTest() throws Exception {
        var user = userService.createUser(new User(null, "Anna",
                "anna@mail.ru", 40, List.of()));
        var request = new PetCreateDto("Murzik", user.getId());

        var response = mockMvc.perform(post("/pets")
                        .contentType(APPLICATION_JSON)
                        .content(mapper.writeValueAsString(request)))
                .andExpect(status()
                        .isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        var pet = mapper.readValue(response, PetResponseDto.class);
        mockMvc.perform(get("/users/" + user.getId()))
                .andExpect(jsonPath("$.pets[0].id").value(pet.id()));
        mockMvc.perform(delete("/pets/" + pet.id()))
                .andExpect(status().isNoContent());
        mockMvc.perform(get("/users/" + user.getId()))
                .andExpect(jsonPath("$.pets").isEmpty());

    }

    @Test
    void updatePetAndCheckUserTest() throws Exception {
        var user = userService.createUser(new User(null, "Alex",
                "alex@yandex.ru", 27, List.of()));

        var request = new PetCreateDto("Murzik", user.getId());
        var response = mockMvc.perform(post("/pets")
                        .contentType(APPLICATION_JSON)
                        .content(mapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        var pet = mapper.readValue(response, PetResponseDto.class);
        var updateRequest = new PetUpdateDto("Barsik");
        mockMvc.perform(put("/pets/" + pet.id())
                        .contentType(APPLICATION_JSON)
                        .content(mapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(pet.id()))
                .andExpect(jsonPath("$.name").value("Barsik"))
                .andExpect(jsonPath("$.userId").value(user.getId()));
        mockMvc.perform(get("/users/" + user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pets[0].id").value(pet.id()))
                .andExpect(jsonPath("$.pets[0].name").value("Barsik"))
                .andExpect(jsonPath("$.pets[0].userId").value(user.getId()));

    }

    @Test
    void createUserWithInvalidDataTest() throws Exception {
        var request = new UserCreateDto("", "invalid-email", -5);

        mockMvc.perform(post("/users")
                        .contentType(APPLICATION_JSON)
                        .content(mapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

    }

    @Test
    void createPetWithNotExistUserTest() throws Exception {
        var request = new PetCreateDto("Murzik", 333L);

        mockMvc.perform(post("/pets")
                        .contentType(APPLICATION_JSON)
                        .content(mapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());

    }


}
