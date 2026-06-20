package com.example.inz.repository;

import com.example.inz.model.UserProfile;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserProfileRepository extends CrudRepository<UserProfile, Integer> {
    Optional<UserProfile> findByAppUser_Id(UUID userId);
}
