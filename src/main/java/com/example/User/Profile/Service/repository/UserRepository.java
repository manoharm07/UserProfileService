package com.example.User.Profile.Service.repository;

import com.example.User.Profile.Service.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserProfile, Long> {

    boolean existsByEmail(String email);
    Optional<UserProfile> findByEmail(String email);
}
