package com.HelpDesk.MicroserviceUser.KafkaConsumer;


import com.HelpDesk.MicroserviceUser.DTO.PriseDeTicketDto;
import com.HelpDesk.MicroserviceUser.Model.User;
import com.HelpDesk.MicroserviceUser.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.kafka.annotation.KafkaListener;

import java.security.Principal;


@Service
public class consumer {

    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    private UserRepo userRepo;

    @KafkaListner(topics="ticket-microservice", groupId="tickets")
    public void consumerKafka(PriseDeTicketDto priseDeTicketDto) {

        User emp=userRepo.findUserByUsername(priseDeTicketDto.getEmployeeName()).orElseThrow(()->new RuntimeException("employee not found"));
        User support_It=userRepo.findById(priseDeTicketDto.getSupportId()).orElseThrow(()->new RuntimeException("SUPPORT_IT not found"));

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(support_It.getUsername());
        message.setTo(emp.getEmail());
        message.setSubject("changement de status");
        message.setText(priseDeTicketDto.getMessage());

        mailSender.send(message);


    }
}
