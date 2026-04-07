package com.develmaster.springmodulithdemo.order;

import com.develmaster.springmodulithdemo.customer.api.CustomerApi;
import com.develmaster.springmodulithdemo.inventory.api.InventoryApi;
import com.develmaster.springmodulithdemo.order.api.CreateOrderCommand;
import com.develmaster.springmodulithdemo.order.api.OrderApi;
import com.develmaster.springmodulithdemo.order.api.OrderResult;
import com.develmaster.springmodulithdemo.order.domain.Order;
import com.develmaster.springmodulithdemo.shared.events.OrderCreatedEvent;
import com.develmaster.springmodulithdemo.order.persistence.OrderRepository;
import java.time.Instant;
import java.util.UUID;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class OrderService implements OrderApi {

  private final OrderRepository orderRepository;
  private final InventoryApi inventoryApi;
  private final CustomerApi customerApi;
  private final ApplicationEventPublisher events;

  public OrderService(
      OrderRepository orderRepository,
      InventoryApi inventoryApi,
      CustomerApi customerApi,
      ApplicationEventPublisher events) {
    this.orderRepository = orderRepository;
    this.inventoryApi = inventoryApi;
    this.customerApi = customerApi;
    this.events = events;
  }

  @Override
  public OrderResult createOrder(CreateOrderCommand command) {
    if (!customerApi.customerExists(command.customerId())) {
      throw new IllegalArgumentException("Müşteri bulunamadı: " + command.customerId());
    }
    if (!inventoryApi.hasSufficientStock(command.productId(), command.quantity())) {
      throw new IllegalArgumentException("Yetersiz stok: " + command.productId());
    }

    UUID id = UUID.randomUUID();
    Order order =
        new Order(id, command.customerId(), command.productId(), command.quantity(), Instant.now());
    orderRepository.save(order);

    events.publishEvent(
        new OrderCreatedEvent(id, command.customerId(), command.productId(), command.quantity()));

    return new OrderResult(id, "CREATED");
  }
}
