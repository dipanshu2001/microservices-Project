package com.microservice.UserService.Controllers;

import com.microservice.UserService.Entities.User;
import com.microservice.UserService.Services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User user1=userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }
    @GetMapping("/{userId}")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId){
        User user=userService.getUserById(userId);
        return ResponseEntity.ok(user);
        // to get ratings given by a user, we have to call rating service
    }
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> allUsers=userService.getAllUser();
        return ResponseEntity.ok(allUsers);
    }
}
