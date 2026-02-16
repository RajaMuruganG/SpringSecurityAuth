package com.demo.quizapp.controller;

import com.demo.quizapp.model.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("user")
public class UserController {

    List<User> userList = new ArrayList<>(List.of(new User(1, "Test", "test@gmail.com"),
            new User(2, "Test123", "test123@gmail.com"),
            new User(3, "Test456", "test456@gmail.com")));

    @GetMapping("/all")
    public List<User> getUsers(){
        return  userList;
    }

    @GetMapping("/csrf-token")
    public CsrfToken getCsrf(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/addUser")
    public List<User> addUser(@RequestBody User user){
        userList.add(user);
        return  userList;
    }
}

