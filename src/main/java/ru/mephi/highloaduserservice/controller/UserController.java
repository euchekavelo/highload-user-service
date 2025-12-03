package ru.mephi.highloaduserservice.controller;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.mephi.highloaduserservice.dto.request.UserRequestDto;
import ru.mephi.highloaduserservice.dto.response.UserResponseDto;
import ru.mephi.highloaduserservice.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public Mono<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        return userService.createUser(userRequestDto);
    }

    @GetMapping
    public Flux<UserResponseDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public Mono<UserResponseDto> getUserById(@PathVariable Long userId) {
        return userService.getUserById(userId);
    }

    @PutMapping("/{userId}")
    public Mono<UserResponseDto> updateUserById(@PathVariable Long userId,
                                                @Valid @RequestBody UserRequestDto userRequestDto) {

        return userService.updateUserById(userId, userRequestDto);
    }

    @DeleteMapping("/{userId}")
    public Mono<Void> deleteUserById(@PathVariable Long userId) {
        return userService.deleteUserById(userId);
    }
}
