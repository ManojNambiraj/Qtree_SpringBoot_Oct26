//    Dependancy Injunction
//    Inverstion of control

package com.qtree.userapp;

import org.springframework.stereotype.Component;

@Component
public class UserRespository {
    String getUsers(){
        return "users list";
    }
}
