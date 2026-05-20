package dev.habialtx3.springboot_apache_kafka;

import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.kafka.test.utils.KafkaTestUtils;
import static org.assertj.core.api.Assertions.*;

import java.time.Duration;
import java.util.List;

@SpringBootTest
@EmbeddedKafka(topics = "greetings", partitions = 1)
public class KafkaMessageTest {
    @Autowired
    private KafkaTemplate<String, String> template;

    @Autowired
    private EmbeddedKafkaBroker embeddedKafka;
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Test
    void sendAndReceiveMessages() {
       var consumerProps = KafkaTestUtils.consumerProps(embeddedKafka, "test-group", true);
       try(Consumer<String,String> consumer = new KafkaConsumer<>(consumerProps, new StringDeserializer(), new StringDeserializer())) {
           consumer.subscribe((List.of("greetings")));

           KafkaTestUtils.getRecords(consumer, Duration.ofSeconds(1));
           kafkaTemplate.send("greetings", "Hello from the test");
           ConsumerRecord<String,String> record = KafkaTestUtils.getSingleRecord(consumer, "greetings" , Duration.ofSeconds(1));

           assertThat(record.value()).isEqualTo("Hello from the test");
       }
    }
}
