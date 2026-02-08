package com.postgraduate.dockerapp;

import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.postgraduate.dockerapp.entity.Message;
import com.postgraduate.dockerapp.repository.MessageRepository;

@SpringBootTest
class TestApiApplicationTests {

	@Autowired
	MessageRepository messageRepository;

	@Autowired
	TestApiApplication testApiApplication;

	@Test
	void contextLoads() {
	}

	@Test
	void testGetAll() {
		List<Message> messages = testApiApplication.getAll();
		assert messages != null;
	}

	@Test
	void testPost() {
		Message message = new Message();
		message.setId(UUID.randomUUID());
		message.setMessage("Hello World");
		testApiApplication.post(message);
		assert messageRepository.findById(message.getId()).isPresent();
		assert messageRepository.findById(message.getId()).get().getMessage().equals("Hello " + message.getId());
	}
}
