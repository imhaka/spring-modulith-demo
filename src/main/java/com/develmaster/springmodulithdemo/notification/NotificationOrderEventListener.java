package com.develmaster.springmodulithdemo.notification;

import lombok.extern.slf4j.Slf4j;

import com.develmaster.springmodulithdemo.shared.DemoCatalog;
import com.develmaster.springmodulithdemo.shared.events.OrderCreatedEvent;

import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationOrderEventListener {

  @ApplicationModuleListener
  public void onOrderCreated(OrderCreatedEvent event) {
    if (DemoCatalog.DAMAGED_PRODUCT.equals(event.productId()) || event.quantity() > 1) {
     // throw new IllegalStateException("HATA: Bildirim modülü kasıtlı hata");
    }

    log.info(
        "[notification] Sipariş bildirimi (demo): müşteri={} sipariş={} ürün={} adet={}",
        event.customerId(),
        event.orderId(),
        event.productId(),
        event.quantity());
  }
}
