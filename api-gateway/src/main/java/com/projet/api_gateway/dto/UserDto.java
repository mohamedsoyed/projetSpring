package com.projet.api_gateway.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Data
public class UserDto {


    private UUID userId;

    private String username;

    private String email;
    private String phone;
    private String fullName;
    private String address;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private Date dateOfBirth;
    private Date CreatedAt;
    private String photoUrl;
    private Boolean active;
    private Set<Role> roles;

    public String getStringRoles() {
       return   roles.stream()
               .map(role->role.name())
               .collect(Collectors.joining(","));
    }

}
