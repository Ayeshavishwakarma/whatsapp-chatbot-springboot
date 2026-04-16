package com.example.chatbot.controller;

import com.example.chatbot.model.MessageRequest;
import com.example.chatbot.model.MessageResponse;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebhookController {

	@PostMapping("/webhook")
	public MessageResponse handleMessage(@RequestBody MessageRequest request)
	{
	    String message = request.getMessage();

	    System.out.println("Received message: " + message);

	    if (message == null) {
	        return new MessageResponse("Invalid input");
	    }

	    String reply;

	    if (message.equalsIgnoreCase("hi")) {
	        reply = "Hello";
	    }
	    else if (message.equalsIgnoreCase("bye")) {
	        reply = "Goodbye";
	    }
	    else {
	        reply = "I don't understand";
	    }

	    return new MessageResponse(reply);
	}}