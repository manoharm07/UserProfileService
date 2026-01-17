package com.example.User.Profile.Service.controller;

import com.example.User.Profile.Service.model.UserProfile;
import com.example.User.Profile.Service.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("profiles")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<?> getUserProfiles(){
        System.out.println("In Get User Profiles");
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/adduser")
    public ResponseEntity<?> createUser(@RequestBody UserProfile user){
        System.out.println("Received user: name=" + user.getName() + ", email=" + user.getEmail() + ", city=" + user.getCity());
        UserProfile saverUser =  userService.saveUser(user);
        return ResponseEntity.ok(saverUser);
    }

    @DeleteMapping("/removeuser/{email}")
    public ResponseEntity<?> deleteUser(@PathVariable("email") String email){
        String deleteUser = userService.deleteUser(email);
        System.out.println("User with name "+deleteUser+" has been removed successfully");
        return ResponseEntity.ok("User with name "+deleteUser+" has been removed successfully");
    }
}
