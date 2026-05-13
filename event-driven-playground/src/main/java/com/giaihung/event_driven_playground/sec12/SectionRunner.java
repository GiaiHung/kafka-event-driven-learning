/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec12;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author mark.hungtruong
 * @version SectionRunner.java, v 0.1 2026年05月12日 7:33 AM mark.hungtruong
 */
public class SectionRunner {

    @SpringBootApplication(scanBasePackages = "com.giaihung.event_driven_playground.${section}.consumer")
    static class Consumer {
        public static void main(String[] args) {
            SpringApplication.run(
                    com.giaihung.event_driven_playground.sec12.SectionRunner.Consumer.class, "--section=sec12", "--config=01-consumer"
            );
        }
    }

    @SpringBootApplication(scanBasePackages = "com.giaihung.event_driven_playground.${section}.producer")
    static class Producer {
        public static void main(String[] args) {
            SpringApplication.run(
                    com.giaihung.event_driven_playground.sec12.SectionRunner.Producer.class, "--section=sec12", "--config=02-producer"
            );
        }
    }
}