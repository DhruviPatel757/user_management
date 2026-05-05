package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    List<User> users = new ArrayList<>();

    @GetMapping("/hello")
    public String hello() {
        return "Hello, backend is working!";
    }
    @GetMapping("/test")
    public String test(){
        return "Test API Working";
    }
    @PostMapping("/user")
    public String createUser(@RequestBody User user){
        users.add(user);
        return "user received: " + user.getName();
    }
    @PostMapping("/email")
    public String createEmail(@RequestBody User email){
        return "user email:" + email.getEmail();
    }
    @PostMapping("/id")
    public String createId(@RequestBody User id){
        return "user id:" + id.getId();
    }

    @GetMapping("/users")
    public List<User> getUsers(){
        return users;
    }    
}