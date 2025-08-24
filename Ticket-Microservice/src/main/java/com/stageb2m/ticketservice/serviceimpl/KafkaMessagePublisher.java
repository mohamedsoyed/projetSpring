package com.stageb2m.ticketservice.serviceimpl;

import com.stageb2m.ticketservice.dto.PriseDeTicketDto;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.concurrent.CompletableFuture;

public class KafkaMessagePublisher {

    @Autowired
    private KafkaTemplate<String,Object> template;

    public void sendMessageToTopic(PriseDeTicketDto priseDeTicketDto){
        CompletableFuture<SendResult<String, Object>> future = template.send("ticket-microservice", priseDeTicketDto);
        future.whenComplete((result,ex)->{
            if (ex == null) {
                System.out.println("Sent message=[" + priseDeTicketDto +
                        "] with offset=[" + result.getRecordMetadata().offset() + "]");
            } else {
                System.out.println("Unable to send message=[" +
                        priseDeTicketDto + "] due to : " + ex.getMessage());
            }
        });

    }
}
