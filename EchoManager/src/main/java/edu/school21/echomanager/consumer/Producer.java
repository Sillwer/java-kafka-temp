package edu.school21.echomanager.consumer;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service // поч сервис а не просто component?
@Profile("producer")
public class Producer implements CommandLineRunner { // что за класс CommandLineRunner
    private final KafkaTemplate<String, String> kafkaTemplate;

    Producer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void run(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(">>> Режим ПРОДЮСЕРА. Введите сообщение для отправки (или 'exit' для выхода):");

        while (true) {
            String input = scanner.nextLine();
            if ("exit".equalsIgnoreCase(input)) break;

            kafkaTemplate.send("test-chat", input);
            System.out.println("Отправлено: " + input);
        }
    }
}
