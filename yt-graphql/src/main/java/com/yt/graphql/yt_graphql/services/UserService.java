package com.yt.graphql.yt_graphql.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yt.graphql.yt_graphql.entities.User;


@Service
public interface UserService{

    //Creating User
    public User createUser(User user);
    //Getting all user
    public List<User> getAllUser();
    //Getting single user
    public User getUserById (int id);
    //Deleting user
    public boolean deletreUserById (int userId);
    //Updating user
    public User updateUser(int userId, User userDetails);

}
