package com.HelpDesk.MicroserviceUser.Service;


import com.HelpDesk.MicroserviceUser.DTO.*;
import com.HelpDesk.MicroserviceUser.Model.User;
import com.HelpDesk.MicroserviceUser.Repository.UserRepo;
import com.HelpDesk.MicroserviceUser.mappers.UpdateUserProfileMapper;
import com.HelpDesk.MicroserviceUser.mappers.UserMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    UpdateUserProfileMapper updateUserProfileMapper;
    @Autowired
    private RestTemplate restTemplate;

    public RegisterResponseDto registerUser(RegisterRequestDto registerRequestDto) {

        if(userRepo.findUserByUsername(registerRequestDto.getUsername()).isPresent()){

            throw new RuntimeException("Username is already exist");
        }
        userRepo.save(userMapper.RequestDtoToUser(registerRequestDto));

        return RegisterResponseDto.builder().etat("succes").build();
    }

    public String  changePassword(UpdateMotDePasseDto updateMotDePasseDto,String name) {

        User user=userRepo.findUserByUsername(name).orElseThrow(()->new RuntimeException("user not found"));
        if(passwordEncoder.matches(updateMotDePasseDto.getOldPassword(),user.getPassword())) {
            user.setPassword(passwordEncoder.encode(updateMotDePasseDto.getNewPassword()));
            userRepo.save(user);
            return "success";
        }
        else {
            return "Password is not correct";
        }
    }

    public String UpdateProfile(UpdateProfileDto updateProfileDto, HttpServletRequest request) {
        User user=userRepo.findUserByUsername(request.getHeader("X-Username"))
                .orElseThrow(()->new RuntimeException("user not found"));

         if(updateProfileDto.getUsername()!=null){
             if(userRepo.findUserByUsername(updateProfileDto.getUsername()).isPresent()){
                 throw new RuntimeException("Username is already exist");
             }
             else{
                 updateUserProfileMapper.updateUserFromDto(updateProfileDto,user);
                 userRepo.save(user);
                 return "success";
             }
         }
         else{
             updateUserProfileMapper.updateUserFromDto(updateProfileDto,user);
             userRepo.save(user);
             return "success";
         }
    }

    public UpdateProfileDto getProfile(HttpServletRequest request){
           User user=userRepo.findUserByUsername(request.getHeader("X-Username")).
                   orElseThrow(()->new RuntimeException("user not found"));

           return userMapper.UserToDtoProfile(user);
    }

    public UserContactDto userContact(UUID user_id) {
        String apiUrl="http://micrservice-ticket/api.ticket/handleTicket";
        List<ticketDto> handeldTickets=restTemplate.getForObject(apiUrl,List.class);
        UserContactDto userContactDto=new UserContactDto();

        for(ticketDto ticket:handeldTickets){
            if(ticket.getUserid().equals(user_id)){
              User user=userRepo.findById(user_id).orElseThrow(()->new RuntimeException("user not found"));
                userContactDto.setEmail(user.getEmail());
                userContactDto.setPhone(user.getPhone());
                userContactDto.setUsername(user.getUsername());
                userContactDto.setAddress(user.getAddress());

            }
        }
        return userContactDto;
    }

    public UpdateProfileDto searchUserByUsername(String username) {
        User user= userRepo.findUserByUsername(username).orElseThrow(()->new RuntimeException("employee non trouvé"));
        return userMapper.UserToDtoProfile(user);
    }

    public List<ticketDto> showTickes() {
        User user=userRepo.findUserByUsername(SecurityContextHolder.getContext().getAuthentication().getName())
                .orElseThrow(()->new RuntimeException("user not found"));
        String apiUrl="http://micrservice-ticket/api/ticket/getMyTickets";
        if(restTemplate.getForObject(apiUrl,List.class).isEmpty()){
            throw new RuntimeException("no ticket for user"+user.getUsername());
        }
        else{
            return restTemplate.getForObject(apiUrl,List.class);
        }
    }

}
