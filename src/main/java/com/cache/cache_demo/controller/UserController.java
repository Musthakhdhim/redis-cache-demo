package com.cache.cache_demo.controller;

import com.cache.cache_demo.model.User;
import com.cache.cache_demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id){
        return userService.findUserById(id);
    }

    @PutMapping("/{id}")
    public User updateById(@PathVariable Integer id, @RequestBody User user){
        return userService.updateUserById(id, user);
    }
}
