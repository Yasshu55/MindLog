package com.example.MindLog.User.Dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersResponseDto {
    String id;
    String username;
}
