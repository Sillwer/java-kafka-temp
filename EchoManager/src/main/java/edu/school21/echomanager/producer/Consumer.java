package edu.school21.echomanager.producer;

import org.springframework.context.annotation.Profile;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Profile("consumer")
public class Consumer { // запуск работы бина берет на себя @KafkaListener?
    @KafkaListener(topics = "test-chat", groupId = "echo-group") // что дает groupId?
    public void listen(String message) {
        System.out.println("\n[Consumer] Получено новое сообщение: " + message);
    }
}
