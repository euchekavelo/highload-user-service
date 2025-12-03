package ru.mephi.highloaduserservice.model;

import lombok.*;

@Data
public class User {

    private long id;
    private String name;
    private String email;
    private String password;
}
