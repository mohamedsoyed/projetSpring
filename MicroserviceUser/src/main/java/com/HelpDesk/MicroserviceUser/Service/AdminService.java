package com.HelpDesk.MicroserviceUser.Service;


import com.HelpDesk.MicroserviceUser.DTO.RegisterRequestDto;
import com.HelpDesk.MicroserviceUser.DTO.RegisterResponseDto;
import com.HelpDesk.MicroserviceUser.DTO.UserDto;
import com.HelpDesk.MicroserviceUser.Model.User;
import com.HelpDesk.MicroserviceUser.Repository.UserRepo;
import com.HelpDesk.MicroserviceUser.mappers.UpdateUserProfileMapper;
import com.HelpDesk.MicroserviceUser.mappers.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AdminService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private UserMapper userMapper;



    public RegisterResponseDto registerAdmin(RegisterRequestDto registerRequestDto) {
        if(userRepo.findUserByUsername(registerRequestDto.getUsername()).isPresent()){
            // throw new UserAlreadyExistException("user already exist");
            throw new RuntimeException("Username is already exist");
        }
        userRepo.save(userMapper.RequestDtoToAdmin(registerRequestDto));

        return RegisterResponseDto.builder().etat("succes").build();
    }

    public RegisterResponseDto registerSupport(RegisterRequestDto registerRequestDto) {
        if(userRepo.findUserByUsername(registerRequestDto.getUsername()).isPresent()){
            // throw new UserAlreadyExistException("user already exist");
            throw new RuntimeException("Username is already exist");
        }
        userRepo.save(userMapper.RequestDtoToSupport(registerRequestDto));

        return RegisterResponseDto.builder().etat("succes").build();
    }

    public List<UserDto> getAllUsers() {
        List<User> users = userRepo.findAll();
        List<UserDto> userDtos = new ArrayList<>();
        for (User user : users) {
            UserDto userdto=new UserDto();
            userDtos.add(userMapper.fromUserToUserDto(user));
        }
        return userDtos;
    }

    public void deleteUser(UUID userId) {
        userRepo.deleteById(userId);

    }

    public UserDto getUser(UUID userId) {
        return userMapper.fromUserToUserDto(userRepo.findById(userId).orElseThrow(()->new RuntimeException("User not found")));
    }
}
