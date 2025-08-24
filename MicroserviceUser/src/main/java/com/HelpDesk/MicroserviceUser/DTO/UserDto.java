package com.HelpDesk.MicroserviceUser.DTO;


import com.HelpDesk.MicroserviceUser.Model.Role;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.Set;
import java.util.UUID;

@Data
public class UserDto {

    private UUID userId;

    private String username;

    private String email;
    private String phone;
    private String fullName;
    private String address;
    @JsonFormat(shape=JsonFormat.Shape.STRING,pattern = "dd-MM-yyyy")
    private Date dateOfBirth;
    private Date CreatedAt;
    private String photoUrl;
    private Boolean active;
    private Set<Role> roles;
}
