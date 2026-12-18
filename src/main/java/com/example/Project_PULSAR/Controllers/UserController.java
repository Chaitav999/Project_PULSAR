package com.example.Project_PULSAR.Controllers;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Project_PULSAR.DTO.ApiResponse;
import com.example.Project_PULSAR.Entities.Users;
import com.example.Project_PULSAR.Services.UserService;

@RestController
public class UserController {

    private UserService service;

    public UserController(UserService service){
        this.service = service;
    }
    
    @GetMapping("/getUser")
    public Optional<Users> getUser(@RequestParam Long userId) {
        return service.getUsers(userId);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody Users users) throws Exception{
        return service.login(users);
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody Users user) throws Exception{
        return service.registerUser(user);
    }
}
