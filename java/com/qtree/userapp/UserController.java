package com.qtree.userapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("")
    String display(){
        userService.printUsers();
        return "Hello world";
    }

    @GetMapping("/{id}")
    String getUserById(@PathVariable int id){
        return "user id: " + id;
    }

    @PostMapping("/createparams")
    String getUserByParams(@RequestParam String name, @RequestParam String password){
        return "user name: " + name + " password: " + password;
    }

    @PostMapping("/create")
    String createUser(@RequestBody String body){
        return "body" + body;
    }

    @PutMapping("/{id}")
    String updateUser(@PathVariable int id){
        return "update id: " + id;
    }

    @DeleteMapping("/{id}")
    String deleteUser(@PathVariable int id){
        return "delete id: " + id;
    }
}
