package dev.rukavanov.userspets.controller;

import dev.rukavanov.userspets.converter.UserDtoConverter;
import dev.rukavanov.userspets.dto.users.UserCreateDto;
import dev.rukavanov.userspets.dto.users.UserResponseDto;
import dev.rukavanov.userspets.dto.users.UserUpdateDto;
import dev.rukavanov.userspets.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final UserDtoConverter userDtoConverter;

    public UserController(UserService userService, UserDtoConverter userDtoConverter) {
        this.userService = userService;
        this.userDtoConverter = userDtoConverter;
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(
            @RequestBody @Valid UserCreateDto request
    ) {
        var savedUser = userService.createUser(userDtoConverter.toUser(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userDtoConverter.toUserResponseDto(savedUser));

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(
            @PathVariable Long id
    ) {
        var user = userService.getUserById(id);
        return ResponseEntity.ok(userDtoConverter.toUserResponseDto(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable Long id,
            @RequestBody @Valid UserUpdateDto request
    ) {
        var user = userService.updateUser(id, request);
        return ResponseEntity.ok(userDtoConverter.toUserResponseDto(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id
    ) {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }
}
