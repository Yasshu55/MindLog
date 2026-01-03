package com.example.MindLog.User.Service.Impl;

import com.example.MindLog.User.Dto.UsersRequestDto;
import com.example.MindLog.User.Dto.UsersResponseDto;
import com.example.MindLog.User.Entity.Users;
import com.example.MindLog.User.Repository.UsersRepository;
import com.example.MindLog.User.Service.UsersService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UsersServiceImpl implements UsersService {
    private final UsersRepository usersRepository;

    public UsersServiceImpl(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public UsersResponseDto createUser(UsersRequestDto usersRequestDto) {
        Users user = new Users();
        user.setName(usersRequestDto.getName());
        user.setUserName(usersRequestDto.getUserName());
        user.setPassword(usersRequestDto.getPassword());
        user.setCreatedAt(LocalDateTime.now());

        Users savedUser = usersRepository.save(user);

        UsersResponseDto usersResponseDto = new UsersResponseDto();
        usersResponseDto.setId(savedUser.getId());
        usersResponseDto.setUsername(savedUser.getUserName());

        return usersResponseDto;
    }
}
