package com.HelpDesk.MicroserviceUser.Controller;

import com.HelpDesk.MicroserviceUser.DTO.UserDto;
import com.HelpDesk.MicroserviceUser.Model.MyUserDetails;
import com.HelpDesk.MicroserviceUser.Model.User;
import com.HelpDesk.MicroserviceUser.Service.JWTService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JWTService jwtService;

    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestParam("token") String jwtToken, HttpServletRequest request) {
        try {
            if (jwtToken != null ) {

                UserDto user = jwtService.authenticateAndSetContext(jwtToken, request);
                return ResponseEntity.ok(user);
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Missing or invalid Authorization header");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token: " + e.getMessage());
        }
    }
} 