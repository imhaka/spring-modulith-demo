package com.develmaster.springmodulithdemo.order.api;

import java.util.UUID;

public record OrderResult(UUID orderId, String status) {}
