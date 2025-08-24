package com.HelpDesk.MicroserviceUser.DTO;


import lombok.Data;

@Data
public class UpdateMotDePasseDto {


    private String oldPassword;
    private String newPassword;
}
