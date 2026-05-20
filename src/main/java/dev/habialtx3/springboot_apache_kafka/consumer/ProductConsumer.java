package dev.habialtx3.springboot_apache_kafka.consumer;

import dev.habialtx3.springboot_apache_kafka.model.CreateProductRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class ProductConsumer {


    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "product-created", groupId = "grup-1")
    public void consume(String message) {
        try {
            CreateProductRequest request = objectMapper.readValue(message, CreateProductRequest.class);
            System.out.println("Terima data produk: " + request.getName());
        } catch (Exception e) {
            System.err.println("Gagal convert JSON ke Objek: " + e.getMessage());
        }
    }
}
