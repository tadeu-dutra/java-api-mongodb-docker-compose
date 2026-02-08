package com.postgraduate.dockerapp;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.postgraduate.dockerapp.entity.Message;
import com.postgraduate.dockerapp.repository.MessageRepository;

@RestController
@SpringBootApplication
public class TestApiApplication {

	private final MessageRepository messageRepository;

	@Autowired
	public TestApiApplication(MessageRepository messageRepository) {
		this.messageRepository = messageRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(TestApiApplication.class, args);
	}

	@GetMapping("/messages")
	@ResponseStatus(HttpStatus.OK)
	public List<Message> getAll() {
		return messageRepository.findAll();
	}

	@PostMapping("/messages")
	@ResponseStatus(HttpStatus.CREATED)
	public void post(@RequestBody Message message) {
		message.setId(UUID.randomUUID());
		message.setMessage("Hello " + message.getId());
		messageRepository.save(message);
	}

}
