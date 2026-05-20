package dev.habialtx3.springboot_apache_kafka.service;

import dev.habialtx3.springboot_apache_kafka.entity.Product;
import dev.habialtx3.springboot_apache_kafka.model.CreateProductRequest;
import dev.habialtx3.springboot_apache_kafka.model.ProductResponse;
import dev.habialtx3.springboot_apache_kafka.repository.ProductRepository;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
public class ProductService {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ValidationService validation;

    @Autowired
    private ObjectMapper objectMapper;

    private ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .category(product.getCategory())
                .build();
    }


    @Transactional
    public ProductResponse create(CreateProductRequest request) {
        validation.validate(request);

        Product product = new Product();

        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setDescription(request.getDescription());

        productRepository.save(product);

        try {
            String jsonMessage = objectMapper.writeValueAsString(request);
            kafkaTemplate.send("product-created", jsonMessage);
        } catch (Exception e) {
            System.err.println("Gagal mengirim data ke Kafka: " + e.getMessage());
        }
        return toProductResponse(product);


    }


}
