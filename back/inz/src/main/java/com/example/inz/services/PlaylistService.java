package com.example.inz.services;

import com.example.inz.DTOs.PlaylistDTOs.PlaylistDTO;
import com.example.inz.model.AppUser;
import com.example.inz.model.Playlist;
import com.example.inz.repository.AppUserRepository;
import com.example.inz.repository.PlaylistRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlaylistService {
    private final PlaylistRepository playlistRepository;
    private final AppUserRepository userRepository;
    public PlaylistService(PlaylistRepository pr, AppUserRepository ur)
    {
        this.playlistRepository = pr;
        this.userRepository = ur;
    }

    public List<PlaylistDTO> getAllUserPlaylists(String username)
    {
        List<Playlist> playlistsList = playlistRepository.findByAppUser_Username(username);
        List<PlaylistDTO> playlistDTOList = new ArrayList<>();

        for(Playlist playlist : playlistsList)
        {
            PlaylistDTO dto = PlaylistDTO.builder()
                    .id(playlist.getId())
                    .name(playlist.getName())
                    .url(playlist.getUrl())
                    .build();
            playlistDTOList.add(dto);
        }
        return playlistDTOList;
    }


    @Transactional
    public void createNewPlaylist(PlaylistDTO dto)
    {
        AppUser user = userRepository.findAppUserByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User: "+dto.getUsername()+" does not exist"));

        Playlist playlist = Playlist.builder()
                .name(dto.getName())
                .appUser(user)
                .url(dto.getUrl())
                .build();

        playlistRepository.save(playlist);
    }

}
