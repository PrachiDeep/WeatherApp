package com.weather.weather_service.controller;

import com.weather.weather_service.dto.response.CityTemperatureDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.weather.weather_service.service.WeatherService;

@RestController

public class WeatherController {
@Autowired
    WeatherService weatherService;

@GetMapping("/api/{city}")
    public ResponseEntity<CityTemperatureDTO> getWeatherUpdatedForCity(@PathVariable String city){
    CityTemperatureDTO response= weatherService.callExternalAPIForWeatherDetails(city);
       return new ResponseEntity(response, HttpStatus.OK);
    }
}
