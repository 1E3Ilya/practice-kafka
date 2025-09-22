package org.example.practicekafka.consumer;

import org.example.practicekafka.Message;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer {

    @KafkaListener(topics = "my-topic", groupId = "my-group")
    public void listen(Message message) {
        System.out.println("Message: " + message.getText());
    }

}
