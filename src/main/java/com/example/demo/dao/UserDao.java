package com.example.demo.dao;

import com.example.demo.model.Users;

import java.util.List;

public interface UserDao {
    Users findBy(int id);

    int update(Users user);

     int deleteById(int id);

    int save(Users user);

    int saveAll(List<Users> users);


}
