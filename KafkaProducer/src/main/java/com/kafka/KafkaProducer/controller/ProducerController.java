package com.kafka.KafkaProducer.controller;

import com.kafka.KafkaProducer.service.ProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer")
public class ProducerController {

    @Autowired
    private ProducerService producerService;


    @PostMapping("/send")
    public void sendMessage(@RequestBody String message){
        producerService.sendMessege(message);
        System.out.println("✅ Sent message: " + message);
    }
}
