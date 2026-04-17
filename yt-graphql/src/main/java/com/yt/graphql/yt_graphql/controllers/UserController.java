package com.yt.graphql.yt_graphql.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.yt.graphql.yt_graphql.entities.User;
import com.yt.graphql.yt_graphql.services.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    //Create User
    @MutationMapping
    public User createUser(@Argument String userName, @Argument String email, @Argument String phoneNumber, @Argument String password){
        User user = new User();
        user.setUserName(userName);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setPassword(password);
        return userService.createUser(user);
    }

    @QueryMapping(name = "getAllUsers")
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

    @QueryMapping
    public User getUserById(@Argument int userId){
        return userService.getUserById(userId);
    }

    @MutationMapping
    public User updateUser(@Argument int userId , @Argument String userName, @Argument String email, @Argument String phoneNumber, @Argument String password){
        User user = userService.getUserById(userId);
        user.setUserName(userName);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setPassword(password);
        return userService.updateUser(userId,user);
    }

    @MutationMapping(name ="deleteUser")
    public boolean deleteUser(@Argument int userId){
        userService.deletreUserById(userId);
        return true;
    }

}
