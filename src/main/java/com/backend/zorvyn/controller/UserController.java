package com.backend.zorvyn.controller;

import com.backend.zorvyn.entity.User;

import com.backend.zorvyn.repo.UserRepo;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/addUser")
public class UserController {
    private final UserRepo userRepo;
    public UserController(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @PostMapping("/add")
    public User create(@RequestBody User user){
        return userRepo.save(user);
    }
    @GetMapping("/User")
    public Optional<User> getUser(@PathVariable Long id){
        return userRepo.findById(id);
    }

}
