package com.HelpDesk.MicroserviceUser.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class PriseDeTicketDto {

    private String employeeName;
    private String message;
    private UUID supportId;
}
