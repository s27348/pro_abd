package com.example.inz.repository;

import com.example.inz.model.AppUser;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;
import java.util.UUID;
public interface AppUserRepository extends CrudRepository<AppUser, UUID> {
    boolean existsAppUserByUsername(String username);
    boolean existsAppUserByEmail(String email);

    Optional<AppUser> findAppUserByUsername(String username);

}
