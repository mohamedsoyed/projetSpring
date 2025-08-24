package com.HelpDesk.MicroserviceUser.Controller;



import com.HelpDesk.MicroserviceUser.DTO.UpdateProfileDto;
import com.HelpDesk.MicroserviceUser.DTO.UserContactDto;
import com.HelpDesk.MicroserviceUser.Service.UserService;
import com.HelpDesk.MicroserviceUser.aop.RequireRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/support")
@RequireRole("SUPPORT_IT")
public class SupportItController {

    @Autowired
    private UserService userService;

    @GetMapping("/getUserContact/{user_id}")
    public ResponseEntity<UserContactDto> getpp(@PathVariable UUID user_id) {
        return ResponseEntity.ok(userService.userContact(user_id));
    }

    @GetMapping("/getEmployee/{username}")
    public ResponseEntity<UpdateProfileDto> searchEmployee(@PathVariable String username) {
        return ResponseEntity.ok(userService.searchUserByUsername(username));
    }

}
