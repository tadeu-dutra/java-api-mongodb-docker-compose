package com.postgraduate.dockerapp.repository;

import java.util.UUID;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.postgraduate.dockerapp.entity.Message;

@Repository
public interface MessageRepository extends MongoRepository<Message, UUID> {

}
