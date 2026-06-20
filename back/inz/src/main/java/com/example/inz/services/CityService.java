package com.example.inz.services;

import com.example.inz.DTOs.LocationDTOs.CityDTO;
import com.example.inz.DTOs.LocationDTOs.GymLocationDTO;
import com.example.inz.model.City;
import com.example.inz.model.GymLocation;
import com.example.inz.repository.CityRepository;
import com.example.inz.repository.GymLocationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CityService {
    private final CityRepository cityRepository;
    private final GymLocationRepository gymLocationRepository;
    public CityService(CityRepository cr, GymLocationRepository gr)
    {
        this.cityRepository = cr;
        this.gymLocationRepository = gr;
    }

    public List<CityDTO> getListOfCities()
    {
        List<CityDTO> cityDTOs = new ArrayList<>();
        Iterable<City> cities = cityRepository.findAll();
        for(City city : cities)
        {
            CityDTO dto = CityDTO.builder()
                    .id(city.getId())
                    .name(city.getName())
                    .build();
            cityDTOs.add(dto);
        }
        return cityDTOs;
    }

    public List<GymLocationDTO> getGymsByCityId(Integer cityId){
        List<GymLocationDTO> gymLocationDTOList = new ArrayList<>();
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new RuntimeException("City with id: "+cityId+" does not exist"));
        for(GymLocation gym : city.getGymLocationSet())
        {
            GymLocationDTO dto = GymLocationDTO.builder()
                    .cityName(city.getName())
                    .name(gym.getName())
                    .build();
            gymLocationDTOList.add(dto);
        }
        return gymLocationDTOList;
    }
}
