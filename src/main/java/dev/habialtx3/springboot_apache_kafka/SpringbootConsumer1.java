package dev.habialtx3.springboot_apache_kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
public class SpringbootConsumer1 {
    public static void main(String[] args) {
        System.setProperty("server.port","8085");

        SpringApplication.run(SpringbootConsumer1.class, args);
    }

    @KafkaListener(topics = "product-created", groupId = "grup-1", properties = {"auto.offset.reset=earliest"})
    public void listen(String message) {
        System.out.println("Received message:\n" + message);
    }

}
