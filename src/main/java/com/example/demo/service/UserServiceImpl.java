package com.example.demo.service;

import com.example.demo.dao.UserDao;
import com.example.demo.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserDao userDao;

    @Override
    public int createUser(Users users) {
        return userDao.save(users);
    }

    @Override
    public Users getUser(int id) {
        return userDao.findBy(id);
    }

    @Override
    public int updateUser(Users user) {
        return userDao.update(user);
    }

    @Override
    public void deleteUser(int id) {
        userDao.deleteById(id);
    }

    @Override
    public int saveAll(List<Users> users) {
        return userDao.saveAll(users);
    }
}
