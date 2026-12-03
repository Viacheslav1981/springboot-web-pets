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
        return new UserCreateDto(user.name(), user.email(), user.age());
    }

    public UserResponseDto toUserResponseDto(User user) {
        return new UserResponseDto(user.id(),
                user.name(),
                user.email(),
                user.age(),
                user.pets()
                        .stream()
                        .map(petDtoConverter::toPetResponseDto)
                        .toList());

    }

//    public User toUserUpdateDto(UserUpdateDto userUpdateDto, User user) {
//        return new User(user.id(),
//                userUpdateDto.name(),
//                userUpdateDto.email(),
//                userUpdateDto.age(),
//                user.pets());
//    }

    public UserUpdateDto toUserUpdate(UserUpdateDto userUpdateDto) {
        return new UserUpdateDto(
                userUpdateDto.name(),
                userUpdateDto.email(),
                userUpdateDto.age());
    }
}
