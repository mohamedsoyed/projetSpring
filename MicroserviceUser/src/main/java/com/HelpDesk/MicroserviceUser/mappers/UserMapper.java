package com.HelpDesk.MicroserviceUser.mappers;

import com.HelpDesk.MicroserviceUser.DTO.RegisterRequestDto;
import com.HelpDesk.MicroserviceUser.DTO.UpdateProfileDto;
import com.HelpDesk.MicroserviceUser.DTO.UserDto;
import com.HelpDesk.MicroserviceUser.Model.MyUserDetails;
import com.HelpDesk.MicroserviceUser.Model.Role;
import com.HelpDesk.MicroserviceUser.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class UserMapper {

    @Autowired
    private PasswordEncoder passwordEncoder;


    public  User RequestDtoToUser(RegisterRequestDto requestDto) {
        User user = new User();
        user.setUsername(requestDto.getUsername());
        user.setEmail(requestDto.getEmail());
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setPhone(requestDto.getPhone());
        user.setAddress(requestDto.getAddress());
        user.setFullName(requestDto.getFullName());
        user.setDateOfBirth(requestDto.getDateOfBirth());

        Set<Role> roles = new HashSet<>();
        roles.add(Role.EMPLOYEE);
        user.setRoles(roles);

        return user;
    }

    public UpdateProfileDto UserToDtoProfile(User user) {
        UpdateProfileDto updateProfileDto = new UpdateProfileDto();
        updateProfileDto.setUsername(user.getUsername());
        updateProfileDto.setEmail(user.getEmail());
        updateProfileDto.setPhone(user.getPhone());
        updateProfileDto.setAddress(user.getAddress());
        updateProfileDto.setFullName(user.getFullName());
        updateProfileDto.setDateOfBirth(user.getDateOfBirth());
        updateProfileDto.setPhotoUrl(user.getPhotoUrl());
        return updateProfileDto;
    }

    public  User RequestDtoToAdmin(RegisterRequestDto requestDto) {
        User user = new User();
        user.setUsername(requestDto.getUsername());
        user.setEmail(requestDto.getEmail());
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setPhone(requestDto.getPhone());
        user.setAddress(requestDto.getAddress());
        user.setFullName(requestDto.getFullName());
        user.setDateOfBirth(requestDto.getDateOfBirth());

        Set<Role> roles = new HashSet<>();
        roles.add(Role.EMPLOYEE);
        roles.add(Role.ADMIN);
        user.setRoles(roles);

        return user;
    }

    public  User RequestDtoToSupport(RegisterRequestDto requestDto) {
        User user = new User();
        user.setUsername(requestDto.getUsername());
        user.setEmail(requestDto.getEmail());
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setPhone(requestDto.getPhone());
        user.setAddress(requestDto.getAddress());
        user.setFullName(requestDto.getFullName());
        user.setDateOfBirth(requestDto.getDateOfBirth());

        Set<Role> roles = new HashSet<>();
        roles.add(Role.EMPLOYEE);
        roles.add(Role.SUPPORT_IT);
        user.setRoles(roles);

        return user;
    }

    public UserDto fromUserToUserDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setUsername(user.getUsername());
        userDto.setEmail(user.getEmail());
        userDto.setPhone(user.getPhone());
        userDto.setAddress(user.getAddress());
        userDto.setFullName(user.getFullName());
        userDto.setDateOfBirth(user.getDateOfBirth());
        userDto.setRoles(user.getRoles());
        return userDto;
    }

    public UserDto fromCustomUserDetailsToDto(MyUserDetails userDetails){
        User user=userDetails.getUser();
        UserDto userDto=new UserDto();
        userDto.setUserId(user.getUserId());
        userDto.setUsername(user.getUsername());
        userDto.setEmail(user.getEmail());
        userDto.setPhone(user.getPhone());
        userDto.setAddress(user.getAddress());
        userDto.setFullName(user.getFullName());
        userDto.setDateOfBirth(user.getDateOfBirth());
        userDto.setRoles(user.getRoles());
        return userDto;
    }
}
