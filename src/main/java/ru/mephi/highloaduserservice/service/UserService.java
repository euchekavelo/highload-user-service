package ru.mephi.highloaduserservice.service;

import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.reactor.ratelimiter.operator.RateLimiterOperator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import ru.mephi.highloaduserservice.dto.request.UserRequestDto;
import ru.mephi.highloaduserservice.dto.response.UserResponseDto;
import ru.mephi.highloaduserservice.exception.UserNotFoundException;
import ru.mephi.highloaduserservice.mapper.UserMapper;
import ru.mephi.highloaduserservice.model.User;
import ru.mephi.highloaduserservice.repository.UserRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository<Long, User> userRepository;
    private final UserMapper userMapper;
    private final RateLimiter rateLimiter;

    public Mono<UserResponseDto> createUser(UserRequestDto userRequestDto) {
        return Mono.fromCallable(() -> {
            User user = userMapper.toUser(userRequestDto);
            User savedUser = userRepository.save(user);

            return userMapper.toUserResponseDto(savedUser);
        })
        .transformDeferred(RateLimiterOperator.of(rateLimiter))
        .doOnSuccess(response -> log.info("Created user with ID: {}", response.getId()))
        .subscribeOn(Schedulers.boundedElastic());
    }

    public Flux<UserResponseDto> getAllUsers() {
        return Flux.fromIterable(userRepository.getAll())
                .map(userMapper::toUserResponseDto)
                .doOnComplete(() -> log.info("Get all users complete."));
    }

    public Mono<UserResponseDto> getUserById(Long userId) {
        return Mono.fromCallable(() -> {
            User findedUser = findUserEntityById(userId);

            return userMapper.toUserResponseDto(findedUser);
        })
        .doOnSuccess(response -> log.info("Get user with ID: {}", response.getId()))
        .subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<UserResponseDto> updateUserById(Long userId, UserRequestDto userRequestDto) {
        return Mono.fromCallable(() -> {
            User findedUser = findUserEntityById(userId);
            User updatedUser = userMapper.toUser(findedUser, userRequestDto);

            return userMapper.toUserResponseDto(userRepository.update(updatedUser));
        })
        .transformDeferred(RateLimiterOperator.of(rateLimiter))
        .doOnSuccess(response -> log.info("Update user with ID: {}", response.getId()))
        .subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> deleteUserById(Long userId) {
       return Mono.fromRunnable(() -> {
           User findedUser = findUserEntityById(userId);

           userRepository.delete(findedUser);
       })
       .transformDeferred(RateLimiterOperator.of(rateLimiter))
       .doOnSuccess(response -> log.info("Delete user with ID: {}", userId))
       .subscribeOn(Schedulers.boundedElastic())
       .then();
    }

    private User findUserEntityById(Long userId) {
        return userRepository.getById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found."));
    }
}
