package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;

import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userService;
    
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user){
        User newUser= userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }
    @GetMapping
    public List<User> getAllUser(){
        return userService.getAllUser();
    }
    @GetMapping("/page/{pageSize}/{pageNumber}")
    public Page<User> pagenationandsorting(@PathVariable int pageSize,@PathVariable int pageNumber){
        return userService.paginationAndSorting(pageSize, pageNumber);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id){
        User nuser=userService.getUserById(id);
        return ResponseEntity.ok(nuser);
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user){
        User updatedUser=userService.updateUser(id,user);
        return ResponseEntity.ok(updatedUser);
    }
    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
    List<User> users = userService.getUsersByRole(role);
    if (users.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No users found with role: " + role);
    }
    return ResponseEntity.ok(users);
}

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email){
        User user=userService.getUserByEmail(email);
        if(user==null){
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found with email: " + email);
        }
        return ResponseEntity.ok(user);
    }
}
