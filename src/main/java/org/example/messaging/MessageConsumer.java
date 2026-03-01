package org.example.messaging;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

@Component
public class MessageConsumer {
    private KafkaConsumer<String, String> consumer;
    private Thread consumerThread;
    private volatile boolean running = true;

    @PostConstruct
    public void consumeMessage() {
        Properties props = new Properties();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "user-event-consumers");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        consumer = new KafkaConsumer<>(props);
        consumer.subscribe(Collections.singleton(MessageProducer.topic));
        consumerThread = new Thread(() -> {
            try {
                while (true) {
                    consumer.poll(Duration.ofMillis(100)).forEach(record -> {
                        System.out.println("Event message received: " + record.value());
                    });
                }
            }
            catch (org.apache.kafka.common.errors.WakeupException e) {
                // Ignore exception if closing
                if (running) throw e;
            }
            finally {
                consumer.close();
            }
        });
        consumerThread.start();
    }

    @PreDestroy
    public void shutDown() {
        running = false;
        consumer.wakeup();
        try {
            consumerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Kafka Consumer closed");
    }

}
