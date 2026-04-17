package com.yt.graphql.yt_graphql.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yt.graphql.yt_graphql.entities.User;
import com.yt.graphql.yt_graphql.helper.Exceptionhelper;
import com.yt.graphql.yt_graphql.repositories.UserRepository;
import com.yt.graphql.yt_graphql.services.UserService;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }


     @Override
    public List<User> getAllUser() {
       return userRepository.findAll();
    }


    @Override
    public User getUserById(int id) {
        User user = userRepository.findById(id).orElseThrow(Exceptionhelper::throwResourceNotFoundException);
        return user;
    }

    public User updateUser(int userId, User userDetails) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setUserName(userDetails.getUserName());
            user.setPassword(userDetails.getPassword());
            user.setEmail(userDetails.getEmail());
            user.setPhoneNumber(userDetails.getPhoneNumber());
            return userRepository.save(user);
        } else {
            throw new RuntimeException("User not found with id: " + userId);
        }
    }

    @Override
    public boolean deletreUserById(int userId) {
        User user = userRepository.findById(userId).orElseThrow(Exceptionhelper::throwResourceNotFoundException);
        userRepository.delete(user);
        return true;
        
    }


   

}
