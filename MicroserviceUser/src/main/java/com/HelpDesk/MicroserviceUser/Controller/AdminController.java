package com.HelpDesk.MicroserviceUser.Controller;


import com.HelpDesk.MicroserviceUser.DTO.RegisterRequestDto;
import com.HelpDesk.MicroserviceUser.DTO.RegisterResponseDto;
import com.HelpDesk.MicroserviceUser.DTO.UserDto;
import com.HelpDesk.MicroserviceUser.Service.AdminService;
import com.HelpDesk.MicroserviceUser.Model.MyUserDetails;
import com.HelpDesk.MicroserviceUser.Service.JWTService;
import com.HelpDesk.MicroserviceUser.aop.RequireRole;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")

public class AdminController {

    @Autowired
    private AdminService adminService;

    @RequireRole("ADMIN")
    @PostMapping("/registeradmin")
    public ResponseEntity<RegisterResponseDto> registerAdmin(@RequestBody RegisterRequestDto registerRequestDto) {
        return ResponseEntity.ok(adminService.registerAdmin(registerRequestDto));
    }
    @RequireRole("ADMIN")
    @PostMapping("/registerSupport")
    public ResponseEntity<RegisterResponseDto> registerSupport(@RequestBody RegisterRequestDto registerRequestDto) {
        return ResponseEntity.ok(adminService.registerSupport(registerRequestDto));
    }
    @RequireRole("ADMIN")
    @DeleteMapping("/deleteEmployee/{id}")
    public void deleteEmployee(@PathVariable UUID id) {
          adminService.deleteUser(id);
    }

    @RequireRole("ADMIN")
    @GetMapping("/getAllEmloyees")
    public ResponseEntity<List<UserDto>> getAllEmployees(){
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    @RequireRole("ADMIN")
    @GetMapping("/getUserById/{user_id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable UUID user_id){
        return  ResponseEntity.ok(adminService.getUser(user_id));
    }
}
