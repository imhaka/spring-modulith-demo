package com.develmaster.springmodulithdemo.notification;

import lombok.RequiredArgsConstructor;

import com.develmaster.springmodulithdemo.order.OrderService;
import com.develmaster.springmodulithdemo.order.persistence.OrderRepository;
import com.develmaster.springmodulithdemo.shared.events.OrderCreatedEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class NotificationOrderEventListener {

  ///  private final OrderRepository orderRepository;

  private static final Logger log = LoggerFactory.getLogger(NotificationOrderEventListener.class);

  @ApplicationModuleListener
  public void onOrderCreated(OrderCreatedEvent event) {
    if (event.quantity() == 2) {
      throw new RuntimeException("Demo");
    }
    log.info("[notification] Sipariş bildirimi (demo): müşteri={} sipariş={} ürün={} adet={}", event.customerId(),
        event.orderId(), event.productId(), event.quantity());
  }
}
