package com.jzdx.example.provider;

import com.jzdx.example.common.model.User;
import com.jzdx.example.common.service.UserService;

public class UserServiceImpl implements UserService {

    public User getUser(User user) {
        System.out.println("用户名：" + user.getName());
        return user;
    }
}