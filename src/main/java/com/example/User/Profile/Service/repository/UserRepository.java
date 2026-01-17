package com.example.User.Profile.Service.repository;

import com.example.User.Profile.Service.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserProfile, Long> {
}
