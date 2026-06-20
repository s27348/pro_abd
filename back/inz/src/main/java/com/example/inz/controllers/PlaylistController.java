package com.example.inz.controllers;

import com.example.inz.DTOs.PlaylistDTOs.PlaylistDTO;
import com.example.inz.services.PlaylistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlist")
@CrossOrigin(origins = "http://localhost:3000")
public class PlaylistController {
    private final PlaylistService service;
    public PlaylistController(PlaylistService playlistService)
    {
        this.service = playlistService;
    }

    @GetMapping("/username/{username}")
    public List<PlaylistDTO> getUsersPlaylists(@PathVariable String username)
    {
        return service.getAllUserPlaylists(username);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addNewPlaylist(@RequestBody PlaylistDTO dto)
    {
        try{
            service.createNewPlaylist(dto);
            return ResponseEntity.ok("Playlist has been added");
        } catch (Exception e)
        {
            return ResponseEntity.badRequest().body("Error: "+e.getMessage());
        }
    }
}
