/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec03.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

/**
 * @author mark.hungtruong
 * @version ProducerConfig.java, v 0.1 2026年03月22日 3:12 PM mark.hungtruong
 */
@Configuration
public class ProducerConfig {

    private static final Logger logger = LoggerFactory.getLogger(ProducerConfig.class);

    @Bean
    public Supplier<String> producer() {
        var counter = new AtomicInteger(0);
        return () -> {
            var msg = "msg-" + counter.incrementAndGet();
            logger.info("Produced message: {}", msg);
            return msg;
        };
    }

    @Bean
    public Supplier<Message<String>> messageProducer() {
        var counter = new AtomicInteger(0);
        return () -> {
            var msg = this.buildMessage(counter.getAndIncrement());
            logger.info("Produced: {}", msg);
            return msg;
        };
    }

    private Message<String> buildMessage(Integer input) {
        return MessageBuilder.withPayload("msg-" + input)
                .setHeader(KafkaHeaders.KEY, "key-" + input)
                .setHeader("trace-id", "trace-" + input)
                .build();
    }
}