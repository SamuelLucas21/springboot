package com.j_test_springboot.springboot.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.j_test_springboot.springboot.List_Users;
import com.j_test_springboot.springboot.model.UserEntity;

@RestController
@RequestMapping("/api/users")
public class APIUsers {
    
    private final List_Users list_Users;

    @Autowired
    private APIUsers(List_Users list_Users) {
        this.list_Users = list_Users;
    }

    @PostMapping
    public ResponseEntity<?> save_user(@RequestBody UserEntity user){
        int index= user.getId();
        if(list_Users.getList_user()
        .containsKey(index)){
            System.out.println("Users already exists!");
            return new ResponseEntity<>(list_Users
                            .getList_user()
                            .get(index),
                             HttpStatus.CONFLICT);
        }
        else{
           index = ++List_Users.values;
           user.setId(index);
           list_Users.getList_user().put(index, user); 
           return new ResponseEntity<>(HttpStatus.CREATED);
        }    
    }

    @GetMapping
    public List<UserEntity> get_Users(){
        return list_Users.getList_user().values().stream().toList();
    }

}
