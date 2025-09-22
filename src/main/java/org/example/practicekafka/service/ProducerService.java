package org.example.practicekafka.service;

import lombok.RequiredArgsConstructor;
import org.example.practicekafka.Message;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ProducerService {

    private final KafkaTemplate<String, Message> kafkaTemplate;

    public void send(String message) {
        Message msg = new Message(message);
        kafkaTemplate.send("my-topic", msg);
    }

}
