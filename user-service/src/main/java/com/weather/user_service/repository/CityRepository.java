package com.weather.user_service.repository;

import com.weather.user_service.entity.Cities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CityRepository extends JpaRepository<Cities, UUID> {
}
