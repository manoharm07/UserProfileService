package com.example.User.Profile.Service.service;

import com.example.User.Profile.Service.model.UserProfile;
import com.example.User.Profile.Service.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Cacheable(value = "users")
    public List<UserProfile> getAllUsers() {
        System.out.println("Fetching from DB...");
        return userRepository.findAll();
    }

    @CacheEvict(value = {"users"}, allEntries = true)
    public UserProfile saveUser(UserProfile user) {
        return userRepository.save(user);
    }

    public String deleteUser(String email){
        UserProfile user = userRepository.findByEmail(email).orElseThrow(() ->  new RuntimeException("User not Found"));
        userRepository.deleteById(user.getId());
        return user.getName();
    }
}
