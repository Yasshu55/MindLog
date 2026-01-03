package com.example.MindLog.User.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersRequestDto {
    @NotBlank
    String name;
    @NotBlank
    String userName;
    @NotBlank
    String password;
}
