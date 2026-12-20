package com.qtree.userapp;

import com.qtree.userapp.models.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/create")
    ResponseEntity<UserModel> createUser(@RequestBody UserModel user){
        return new ResponseEntity<>(userService.createUser(user), HttpStatus.CREATED);
    }

    @GetMapping("/users")
    ResponseEntity<List<UserModel>> getAllUsers(){
        try{
            return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>((List<UserModel>) null, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/users/{id}")
    ResponseEntity<UserModel> getAllUsers(@PathVariable Long id){
        try{
            return new ResponseEntity<>(userService.getUserById(id), HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/edit/{id}")
    ResponseEntity<UserModel> editUser(@PathVariable Long id, @RequestBody UserModel user){
        try{
            return new ResponseEntity<>(userService.updateUser(id, user), HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete/{id}")
    void deleteUser(@PathVariable Long id){
            userService.deleteUser(id);
    }
}
