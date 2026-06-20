package com.example.inz.repository;

import com.example.inz.model.Playlist;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PlaylistRepository extends CrudRepository<Playlist, Integer> {
    List<Playlist> findByAppUser_Username(String username);
}
