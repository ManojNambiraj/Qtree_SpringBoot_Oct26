package com.qtree.userapp;

import com.qtree.userapp.models.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public UserModel createUser(UserModel user){
        return userRepository.save(user);
    }

    public List<UserModel> getAllUsers(){
        return userRepository.findAll();
    }

    public UserModel getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));
    }

    public UserModel updateUser(Long id, UserModel user){
        UserModel existingUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));

        existingUser.setName(user.getName());
        existingUser.setAge(user.getAge());
        existingUser.setEmail(user.getEmail());
        existingUser.setMobile(user.getMobile());
        existingUser.setPassword(user.getPassword());

        return userRepository.save(existingUser);
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }


}
