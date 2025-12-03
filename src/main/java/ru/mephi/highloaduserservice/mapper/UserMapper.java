package ru.mephi.highloaduserservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import ru.mephi.highloaduserservice.dto.request.UserRequestDto;
import ru.mephi.highloaduserservice.dto.response.UserResponseDto;
import ru.mephi.highloaduserservice.model.User;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {

    User toUser(UserRequestDto userRequestDto);

    User toUser(@MappingTarget User user, UserRequestDto userRequestDto);

    UserResponseDto toUserResponseDto(User user);
}
