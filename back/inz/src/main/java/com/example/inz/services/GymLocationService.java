package com.example.inz.services;
import com.example.inz.repository.CityRepository;
import com.example.inz.repository.GymLocationRepository;
import org.springframework.stereotype.Service;

@Service
public class GymLocationService {
    private final GymLocationRepository gymLocationRepository;
    private final CityRepository cityRepository;
    public GymLocationService(GymLocationRepository gr, CityRepository cr)
    {
        this.gymLocationRepository = gr;
        this.cityRepository = cr;
    }
}
