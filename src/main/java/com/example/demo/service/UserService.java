package com.example.demo.service;

import com.example.demo.model.Users;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {
   public int createUser(Users user);

   public Users getUser(int id);

    int updateUser(Users user);

    void deleteUser(int id);

    int saveAll(List<Users> users);
}
