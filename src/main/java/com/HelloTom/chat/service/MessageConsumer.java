package com.HelloTom.chat.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.HelloTom.chat.config.RabbitQueConfig;
import com.HelloTom.chat.dto.ChatMessage;

@Service
public class MessageConsumer {
	
	 @RabbitListener(queues = RabbitQueConfig.QUEUE)
	    public void receiveMessage(ChatMessage chatMessage) {
	        System.out.println("📥 Message Received: " + chatMessage.getMessage());

	        // ✅ Optionally: Save to DB, forward to WebSocket, etc.
	    }

}
