package com.HelloTom.chat.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;


public class ChatMessage {
	
	
	    private String sender;
	    private String receiver;
	    private String message;
	    private LocalDateTime timestamp=LocalDateTime.now();
		public String getSender() {
			return sender;
		}
		public void setSender(String sender) {
			this.sender = sender;
		}
		public String getReceiver() {
			return receiver;
		}
		public void setReceiver(String receiver) {
			this.receiver = receiver;
		}
		public String getMessage() {
			return message;
		}
		public void setMessage(String message) {
			this.message = message;
		}
		public LocalDateTime getTimestamp() {
			return timestamp;
		}
		public void setTimestamp(LocalDateTime timestamp) {
			this.timestamp = timestamp;
		}
	    
	    
	


}
