package com.HelpDesk.MicroserviceUser.DTO;


import lombok.Data;

@Data
public class UserContactDto {

    private String username;
    private String phone;
    private String email;
    private String address;
}
