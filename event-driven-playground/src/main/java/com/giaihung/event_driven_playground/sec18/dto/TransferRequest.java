/*
 * Ant Group
 * Copyright (c) 2004-2026 All Rights Reserved.
 */
package com.giaihung.event_driven_playground.sec18.dto;

/**
 * @author mark.hungtruong
 * @version TransferRequest.java, v 0.1 2026年03月04日 9:24 PM mark.hungtruong
 */
public record TransferRequest(String fromAccount,
                              String toAccount,
                              Integer amount) {
}