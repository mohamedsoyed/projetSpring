package com.HelpDesk.MicroserviceUser.DTO;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class UpdateProfileDto {

    private String username;
    private String email;
    private String phone;
    private String fullName;
    private String address;
    @JsonFormat(shape=JsonFormat.Shape.STRING,pattern = "dd-MM-yyyy")
    private Date dateOfBirth;
    private String photoUrl;
}
