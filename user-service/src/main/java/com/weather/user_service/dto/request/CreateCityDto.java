package com.weather.user_service.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateCityDto {
    String cityName;
    Double latitude;
    Double longitude;
    Double elevation;
    String featureCode;
    String countryCode;
    String timezone;
    String country;
}
