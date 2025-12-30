package com.weather.user_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailsDto {
    String userId;
    String userName;
    String email;
    List<CityDetailsDto> cities;
}
