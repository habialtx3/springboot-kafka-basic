package dev.habialtx3.springboot_apache_kafka.controller;

import dev.habialtx3.springboot_apache_kafka.model.CreateProductRequest;
import dev.habialtx3.springboot_apache_kafka.model.ProductResponse;
import dev.habialtx3.springboot_apache_kafka.model.WebResponse;
import dev.habialtx3.springboot_apache_kafka.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping(
            path = "/api/products",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    WebResponse<ProductResponse> create(@RequestBody CreateProductRequest request) {
        ProductResponse response = productService.create(request);

        return WebResponse.<ProductResponse>builder()
                .data(response)
                .build();
    }

}
