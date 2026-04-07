package com.develmaster.springmodulithdemo.order.api;

import java.util.UUID;

public record CreateOrderCommand(UUID customerId, String productId, int quantity) {}
