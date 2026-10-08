package com.qtree.userapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRespository userRespository;

    public void printUsers(){
        System.out.println(userRespository.getUsers());
    }
}
