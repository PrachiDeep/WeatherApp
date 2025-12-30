package com.weather.user_service.service;

import com.weather.user_service.dto.request.CreateUserDto;
import com.weather.user_service.dto.response.CityDetailsDto;
import com.weather.user_service.dto.response.UserDetailsDto;
import com.weather.user_service.entity.Users;
import com.weather.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;


@Transactional(rollbackFor = Exception.class)
    public UserDetailsDto createUser(CreateUserDto createUserDto ){
       Users user= Users.builder().
               userName(createUserDto.getUserName()).
               email(createUserDto.getEmail()).
               password(createUserDto.getPassword())
               .build();

       Users createdUser=userRepository.save(user);
       UserDetailsDto response=  UserDetailsDto.builder().
                userId(createdUser.getUserId().toString()).
                email(createdUser.getEmail().toString()).
                userName(createdUser.getUserName().toString())
                .build();

       return response;

    }

    public UserDetailsDto fetchUserById (UUID id ){
       Users user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        List<CityDetailsDto> cityDtos = user.getUserCity().stream()
                .map(uc -> CityDetailsDto.builder()
                        .cityName(uc.getCity().getCityName())
                        .latitude(uc.getCity().getLatitude())
                        .longitude(uc.getCity().getLongitude())
                        .build())
                .toList();
        UserDetailsDto userDetails= UserDetailsDto.builder().
                userId(user.getUserId().toString()).
                userName(user.getUserName()).
                email(user.getEmail()).
                cities(cityDtos).
                build();
        return userDetails;
    }

}
