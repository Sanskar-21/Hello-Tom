package com.HelloTom.chat.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HelloTom.chat.config.RabbitQueConfig;
import com.HelloTom.chat.dto.ChatMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class MessageProducer {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMessage(ChatMessage chatMessage) throws JsonProcessingException {
//    	ObjectMapper objectMapper = new ObjectMapper();
//    	String jsonMessage = objectMapper.writeValueAsString(chatMessage);
        rabbitTemplate.convertAndSend(RabbitQueConfig.EXCHANGE, RabbitQueConfig.ROUTING_KEY, "hi");
    }
}

