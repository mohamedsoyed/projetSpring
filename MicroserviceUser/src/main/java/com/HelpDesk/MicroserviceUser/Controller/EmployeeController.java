package com.HelpDesk.MicroserviceUser.Controller;


import com.HelpDesk.MicroserviceUser.DTO.*;
import com.HelpDesk.MicroserviceUser.Service.AutheticationService;
import com.HelpDesk.MicroserviceUser.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.HeaderParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    @Autowired
    private AutheticationService autheticationService;

    @Autowired
    private UserService userService;


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto loginrequestdto){
        return  ResponseEntity.ok(autheticationService.login(loginrequestdto));
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request){
        return  ResponseEntity.ok(autheticationService.logout(request));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> registerUser(@RequestBody RegisterRequestDto registerRequestDto){
        return  ResponseEntity.ok((userService.registerUser(registerRequestDto)));
    }

    @PostMapping("/updateMotDePasse")
    public String changeMdp(@RequestBody UpdateMotDePasseDto updateMotDePasseDto,HttpServletRequest request){
        return userService.changePassword(updateMotDePasseDto,request.getHeader("X-Username"));
    }

    @PostMapping("/updateProfile")
    public String updateProfile(@RequestBody UpdateProfileDto updateProfileDto,HttpServletRequest request){
        return userService.UpdateProfile(updateProfileDto,request);
    }

    // l'utilisateur veut voir son profile et qui bien sur deja authetifier
    @GetMapping("/getProfile")
    public ResponseEntity<UpdateProfileDto> getProfile(HttpServletRequest request){
        return ResponseEntity.ok(userService.getProfile(request));
    }



}
