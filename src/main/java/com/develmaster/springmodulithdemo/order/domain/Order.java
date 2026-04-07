package com.develmaster.springmodulithdemo.order.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

/**
 * Sipariş aggregate’i; JPA ile H2’ye yazılır. Böylece sipariş kaydı ile {@code EVENT_PUBLICATION}
 * aynı transaction’da kapanır ve outbox sunumunda net görülür.
 */
@Entity
@Table(name = "demo_orders")
public class Order {

  @Id private UUID id;

  @Column(nullable = false, name = "customer_id")
  private UUID customerId;

  @Column(nullable = false, name = "product_id")
  private String productId;

  @Column(nullable = false)
  private int quantity;

  @Column(nullable = false, name = "created_at")
  private Instant createdAt;

  protected Order() {}

  public Order(UUID id, UUID customerId, String productId, int quantity, Instant createdAt) {
    this.id = id;
    this.customerId = customerId;
    this.productId = productId;
    this.quantity = quantity;
    this.createdAt = createdAt;
  }

  public UUID getId() {
    return id;
  }

  public UUID getCustomerId() {
    return customerId;
  }

  public String getProductId() {
    return productId;
  }

  public int getQuantity() {
    return quantity;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }
}
