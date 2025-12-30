package com.weather.weather_service.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class InnerCityDTO {
    Integer id ;
    String name ;
    Double latitude;
    Double longitude;
    Double elevation;
    @JsonProperty("feature_code")
    String featureCode;
    @JsonProperty("country_code")
    String countryCode;
    String timezone;
    Long population;
    String country;

}
