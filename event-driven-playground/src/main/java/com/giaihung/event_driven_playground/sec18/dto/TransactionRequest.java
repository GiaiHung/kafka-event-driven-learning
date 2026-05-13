/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec18.dto;

/**
 * @author mark.hungtruong
 * @version TransactionRequest.java, v 0.1 2026年03月04日 9:25 PM mark.hungtruong
 */
public record TransactionRequest(String account,
                                 Integer amount,
                                 TransactionType type) {
}