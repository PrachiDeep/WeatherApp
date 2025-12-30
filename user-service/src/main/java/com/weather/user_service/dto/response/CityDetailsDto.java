package com.weather.user_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CityDetailsDto {
    UUID cityId;
    String cityName;
    Double latitude;
    Double longitude;
    Double elevation;
    String featureCode;
    String countryCode;
    String timezone;
    String country;
}
