package com.example.MindLog.User.Service;

import com.example.MindLog.User.Dto.UsersRequestDto;
import com.example.MindLog.User.Dto.UsersResponseDto;
import com.example.MindLog.User.Entity.Users;

public interface UsersService {
    UsersResponseDto createUser(UsersRequestDto usersRequestDto);
}
