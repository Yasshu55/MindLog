package com.example.MindLog.User.Controller;

import com.example.MindLog.User.Dto.UsersRequestDto;
import com.example.MindLog.User.Dto.UsersResponseDto;
import com.example.MindLog.User.Service.UsersService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class UserController {
    private final UsersService usersService;

    public UserController(UsersService usersService) {
        this.usersService = usersService;
    }

    @PostMapping("/createUser")
    public ResponseEntity<UsersResponseDto> createUser( @RequestBody UsersRequestDto dto){
        UsersResponseDto response = usersService.createUser(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
