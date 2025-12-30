package com.weather.weather_service.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CityTemperatureDTO {
    TemperatureList hourly;
    @JsonProperty("hourly_units")
    HourlyUnits hourlyUnits;
    Double elevation ;
    String timezoneAbbreviation;
    String timezone;

}

@Data
class TemperatureList{
    @JsonProperty("temperature_2m")
    List<Double> temperature;
    List<LocalDateTime> time;
}

@Data
class HourlyUnits {
    String time ;
    @JsonProperty("temperature_2m")
    String temperature;
}