package com.HelloTom.chat.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.HelloTom.chat.dto.ChatMessage;
import com.HelloTom.chat.service.MessageProducer;
import com.fasterxml.jackson.core.JsonProcessingException;

@RestController
public class SendMessageController {
	
	   @Autowired
	    private MessageProducer producer;

	    @PostMapping("/send")
	    public ResponseEntity<String> sendMessage(@RequestBody ChatMessage message) throws JsonProcessingException {
	    	
	        producer.sendMessage(message);
	        
	        return ResponseEntity.ok("Message sent");
	        
	    }

}
