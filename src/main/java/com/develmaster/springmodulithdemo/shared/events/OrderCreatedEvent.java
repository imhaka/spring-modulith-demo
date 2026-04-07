package com.develmaster.springmodulithdemo.shared.events;

import java.util.UUID;

/** Sipariş oluştuğunda modüller birbirine buradan haber verir: order yollar, stok ve bildirim dinler. */
public record OrderCreatedEvent(UUID orderId, UUID customerId, String productId, int quantity) {}
