package dev.rukavanov.userspets.converter;

import dev.rukavanov.userspets.dto.users.UserCreateDto;
import dev.rukavanov.userspets.dto.users.UserResponseDto;
import dev.rukavanov.userspets.dto.users.UserUpdateDto;
import dev.rukavanov.userspets.model.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserDtoConverter {
    private final PetDtoConverter petDtoConverter;

    public UserDtoConverter(PetDtoConverter petDtoConverter) {
        this.petDtoConverter = petDtoConverter;
    }


    public User toUser(UserCreateDto userCreateDto) {
        return new User(null,
                userCreateDto.name(),
                userCreateDto.email(),
                userCreateDto.age(),
                List.of());
    }

    public UserCreateDto toUserCreateDto(User user) {
        return new UserCreateDto(user.getName(), user.getEmail(), user.getAge());
    }

    public UserResponseDto toUserResponseDto(User user) {
        return new UserResponseDto(user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                user.getPets()
                        .stream()
                        .map(petDtoConverter::toPetResponseDto)
                        .toList());

    }

    public UserUpdateDto toUserUpdate(UserUpdateDto userUpdateDto) {
        return new UserUpdateDto(
                userUpdateDto.name(),
                userUpdateDto.email(),
                userUpdateDto.age());
    }
}
