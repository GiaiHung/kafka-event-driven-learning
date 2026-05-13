/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec18.processor;

import com.giaihung.event_driven_playground.sec18.dto.TransactionRequest;
import com.giaihung.event_driven_playground.sec18.dto.TransactionType;
import com.giaihung.event_driven_playground.sec18.dto.TransferRequest;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

/**
 * @author mark.hungtruong
 * @version ProcessorConfig.java, v 0.1 2026年03月04日 9:39 PM mark.hungtruong
 */
@Configuration
public class ProcessorConfig {

    private static final String TRANSACTION_REQUEST_OUT = "transaction-request-out";
    private final StreamBridge streamBridge;

    public ProcessorConfig(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }
    
    @Bean
    public Consumer<Message<TransferRequest>> processor() {
        return message -> {
            var messageKey = message.getHeaders().get(KafkaHeaders.RECEIVED_KEY, String.class);
            switch (messageKey) {
                case "1" -> this.handleTransferRequest(message.getPayload(), noop(), noop()); // success
                case "2" ->
                        this.handleTransferRequest(message.getPayload(), noop(), simulateFailure(100)); // always fails
                case "3" -> this.handleTransferRequest(message.getPayload(), simulateFailure(30), simulateFailure(30));
                case null, default -> throw new IllegalArgumentException("invalid key");
            }
        };
    }

    private void handleTransferRequest(TransferRequest request, Runnable runnable1, Runnable runnable2) {
        TransactionRequest debitRequest = new TransactionRequest(request.fromAccount(), request.amount(), TransactionType.DEBIT);

        TransactionRequest creditRequest = new TransactionRequest(request.toAccount(), request.amount(), TransactionType.CREDIT);

        // emit credit request
        this.streamBridge.send(TRANSACTION_REQUEST_OUT, creditRequest);
        this.runWithDelay(runnable1);

        // emit debit request
        this.streamBridge.send(TRANSACTION_REQUEST_OUT, debitRequest);
        this.runWithDelay(runnable2);
    }

    private Runnable noop() {
        return () -> {};
    }

    private Runnable simulateFailure(int failurePercentage) {
        return () -> {
            if(ThreadLocalRandom.current().nextInt(1, 101) <= failurePercentage) {
                throw new RuntimeException("Oops");
            }
        };
    }

    private void runWithDelay(Runnable runnable){
        try {
            Thread.sleep(Duration.ofSeconds(3));
            runnable.run();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}