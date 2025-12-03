package ru.mephi.highloaduserservice.dto.response;

import lombok.Data;

@Data
public class UserResponseDto {

    private long id;
    private String name;
    private String email;
}
