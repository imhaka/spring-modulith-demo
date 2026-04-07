package com.develmaster.springmodulithdemo.order.domain;

import java.time.Instant;
import java.util.UUID;

/**
 * Siparişin domain modeli — yalnızca order modülü içinde dolaşmalı. Başka modüller bu kayda doğrudan
 * uzanmamalı; isterseniz Modulith yapı testleriyle bunu baştan sona zorunlu kılabilirsiniz.
 */
public record Order(
    UUID id, UUID customerId, String productId, int quantity, Instant createdAt) {}
