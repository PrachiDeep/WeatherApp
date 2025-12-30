package com.weather.user_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Cities {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID cityId;
    String cityName;
    Double latitude;
    Double longitude;
    Double elevation;
    String featureCode;
    String countryCode;
    String timezone;
    String country;

    @OneToMany(mappedBy = "city", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    List<UserCity> userCity;

}
