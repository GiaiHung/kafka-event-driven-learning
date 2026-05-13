/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author mark.hungtruong
 * @version SectionRunner.java, v 0.1 2026年03月01日 9:22 AM mark.hungtruong
 */
@SpringBootApplication
public class SectionRunner {
    public static void main(String[] args) {
        // SpringApplication.run(SectionRunner.class, "--section=sec01", "--config=01-simple-consumer");
        SpringApplication.run(SectionRunner.class, "--section=sec01", "--config=04-multiple-topics");
    }
}