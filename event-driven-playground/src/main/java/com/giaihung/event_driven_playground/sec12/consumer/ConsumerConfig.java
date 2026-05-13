/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec12.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

/**
 * @author mark.hungtruong
 * @version ConsumerConfig.java, v 0.1 2026年05月12日 7:54 AM mark.hungtruong
 */
@Configuration
public class ConsumerConfig {

    private static final Logger logger = LoggerFactory.getLogger(ConsumerConfig.class);

    @Bean
    public Consumer<Message<List<String>>> consumer() {
        var counter = new AtomicInteger(0);
        return message -> {
            List<String> payload = message.getPayload();

            // Batch-level headers - these are Lists, one entry per message
            List<byte[]> keys = message.getHeaders().get(KafkaHeaders.RECEIVED_KEY, List.class);
            List<Integer> partitions = message.getHeaders().get(KafkaHeaders.RECEIVED_PARTITION, List.class);
            List<Long> offsets = message.getHeaders().get(KafkaHeaders.OFFSET, List.class);
            List<String> topics = message.getHeaders().get(KafkaHeaders.RECEIVED_TOPIC, List.class);

            logger.info("=== Batch Received ===");
            logger.info("Batch size    : {}", payload.size());
            logger.info("Topics        : {}", topics);
            logger.info("Partitions    : {}", partitions);
            logger.info("Offset range  : {} -> {}", offsets.get(0), offsets.get(offsets.size() - 1));
            logger.info("Total processed: {}", counter.addAndGet(payload.size()));
        };
    }
}