package com.example.demo.controller;


import com.example.demo.model.Users;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/createUser")
    public String createUser(@RequestBody Users user) {
        userService.createUser(user);

        return "User Created successfully";

    }

    @GetMapping("/getUser/{id}")
    public Users getUser(@PathVariable int id) {

        return userService.getUser(id);

    }

    @PutMapping("/updateUser")
    public String updateUser(@RequestBody Users user) {
        userService.updateUser(user);
        return "User updated";
    }

    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return "Use deleted";
    }

    @PostMapping("/saveAll")
    public String saveAllUsers(List<Users> users) {
        userService.saveAll(users);
        return "Users saved";
    }

}

