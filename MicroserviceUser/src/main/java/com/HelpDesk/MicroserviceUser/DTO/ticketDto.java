package com.HelpDesk.MicroserviceUser.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ticketDto {

    private Integer id;
    private String serialNumber;
    private String title;
    private String libelle;
    private UUID userid;
    private String employeeName;
    private String itSupportId;
}
