package dev.habialtx3.springboot_apache_kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class SpringbootApacheKafkaApplication {

	public static void main(String[] args) {

		SpringApplication.run(SpringbootApacheKafkaApplication.class, args);
	}

	//Spring gonna pick up any newtopic beand and hands on kafka admin
	//admin client use create if not exist cal.
	//	the broker just shrugs and move on
	@Bean
	NewTopic productCreatedTopic() {
		return TopicBuilder.name("product-created")
				.partitions(2)
				.replicas(3)
				.build();
	}



}
