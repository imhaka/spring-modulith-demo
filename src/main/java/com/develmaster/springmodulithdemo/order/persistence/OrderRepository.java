package com.develmaster.springmodulithdemo.order.persistence;

import com.develmaster.springmodulithdemo.order.domain.Order;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

  private final java.util.concurrent.ConcurrentHashMap<UUID, Order> store =
      new java.util.concurrent.ConcurrentHashMap<>();

  public Order save(Order order) {
    store.put(order.id(), order);
    return order;
  }

  public Optional<Order> findById(UUID id) {
    return Optional.ofNullable(store.get(id));
  }
}
