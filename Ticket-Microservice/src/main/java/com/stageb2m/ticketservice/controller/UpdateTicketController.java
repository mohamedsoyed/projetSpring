package com.stageb2m.ticketservice.controller;


import com.stageb2m.ticketservice.Mappers.TicketMapper;
import com.stageb2m.ticketservice.aop.RequiredRole;
import com.stageb2m.ticketservice.dto.PriseDeTicketDto;
import com.stageb2m.ticketservice.dto.TicketDtoItSupportResponse;
import com.stageb2m.ticketservice.dto.UpdateTicketRequest;
import com.stageb2m.ticketservice.models.Ticket;
import com.stageb2m.ticketservice.service.UpdateTicketService;
import com.stageb2m.ticketservice.serviceimpl.KafkaMessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("api/ticket")
@CrossOrigin("localhost:4200")
public class UpdateTicketController {
    @Autowired
    UpdateTicketService updateTicketService;

    @Autowired
    private KafkaMessagePublisher publisiherService;


    @PutMapping("/update")
    public Map<String, TicketDtoItSupportResponse> updateTicket(@RequestBody UpdateTicketRequest request) {
        return Map.of("ticket",updateTicketService.updateTicket(request).get("ticket"));
    }

    //prise de ticket par le support-it
    @RequiredRole("SUPPORT_IT")
    @PostMapping("/priseTicket/{supportId}")
    public void PriseDeTicket(@RequestBody Ticket ticket,@PathVariable UUID supportId){
        String message=("Ticket pris par le Support_IT"+supportId);
        PriseDeTicketDto priseDeTicketDto=new PriseDeTicketDto(ticket.getEmployeeName(),message,supportId);
        publisiherService.sendMessageToTopic(priseDeTicketDto);
    }

}
