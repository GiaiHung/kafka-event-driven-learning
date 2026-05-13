/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec03.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;

import java.util.function.Consumer;

/**
 * @author mark.hungtruong
 * @version ConsumerConfig.java, v 0.1 2026年03月22日 3:12 PM mark.hungtruong
 */
@Configuration
public class ConsumerConfig {

    private static final Logger logger = LoggerFactory.getLogger(ConsumerConfig.class);

    @Bean
    public Consumer<String> consumer() {
        return msg -> logger.info("Received: {}", msg);
    }

    @Bean
    public Consumer<Message<String>> messageConsumer() {
        return this::handleMessage;
    }

    private void handleMessage(Message<String> message) {
        logger.info("Message: {}", message);

        var headers = message.getHeaders();

        logger.info("Key: {} - Payload: {} - Trace ID: {}",
                headers.get(KafkaHeaders.RECEIVED_KEY),
                message.getPayload(),
                headers.get("trace-id")
        );
    }
}