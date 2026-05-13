/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author mark.hungtruong
 * @version SectionRunner.java, v 0.1 2026年03月22日 3:20 PM mark.hungtruong
 */
public class SectionRunner {

    @SpringBootApplication(scanBasePackages = "com.giaihung.event_driven_playground.${section}.consumer")
    static class Consumer {
        public static void main(String[] args) {
            SpringApplication.run(
                    Consumer.class, "--section=sec03", "--config=03-message-consumer"
            );
        }
    }

    @SpringBootApplication(scanBasePackages = "com.giaihung.event_driven_playground.${section}.producer")
    static class Producer {
        public static void main(String[] args) {
            SpringApplication.run(
                    Producer.class, "--section=sec03", "--config=04-message-producer"
            );
        }
    }
}