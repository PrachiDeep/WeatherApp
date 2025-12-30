package com.weather.weather_service.service;


import com.weather.weather_service.dto.response.CityDetailsDTO;
import com.weather.weather_service.dto.response.CityTemperatureDTO;
import com.weather.weather_service.dto.response.InnerCityDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class WeatherService {
    @Autowired
    WebClient openMeteoClient;
    public CityTemperatureDTO callExternalAPIForWeatherDetails(String city){
        CityDetailsDTO cityDetails= getCityLocation(city);
        CityTemperatureDTO temp= getCityWeatherByCityDetails(cityDetails);
        return temp;
    }

    public  CityDetailsDTO getCityLocation(String cityName) {
        String url = "https://geocoding-api.open-meteo.com/v1/search?name="+cityName+"&count=1";

       CityDetailsDTO response =   openMeteoClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(CityDetailsDTO.class)
                .block();
        System.out.println("cityyyy"+response);
return response;

    }

    public CityTemperatureDTO getCityWeatherByCityDetails( CityDetailsDTO  cityDetails) {


        List<InnerCityDTO>  results =  cityDetails.getResults();
        InnerCityDTO first = results.get(0);

        String latitude =first.getLatitude().toString();
        String longitude =first.getLongitude().toString();

        String url = "https://api.open-meteo.com/v1/forecast?latitude="+latitude+"&longitude="+longitude+"&hourly=temperature_2m";

        CityTemperatureDTO response =   openMeteoClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(CityTemperatureDTO.class)
                .block();
        System.out.println("response"+response);

        System.out.println("url"+latitude+" "+longitude);
return response;

    }

}
