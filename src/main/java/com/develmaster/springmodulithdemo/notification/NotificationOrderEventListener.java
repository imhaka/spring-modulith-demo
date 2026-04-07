package com.develmaster.springmodulithdemo.notification;

import com.develmaster.springmodulithdemo.shared.DemoCatalog;
import com.develmaster.springmodulithdemo.shared.events.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationOrderEventListener {

  private static final Logger log = LoggerFactory.getLogger(NotificationOrderEventListener.class);

  @ApplicationModuleListener
  public void onOrderCreated(OrderCreatedEvent event) {
    if (DemoCatalog.OUTBOX_NOTIFICATION_FAIL_SKU.equals(event.productId()) || event.quantity() > 1) {
      throw new IllegalStateException("demo: bildirim modülü kasıtlı hata");
    }

    log.info(
        "[notification] Sipariş bildirimi (demo): müşteri={} sipariş={} ürün={} adet={}",
        event.customerId(),
        event.orderId(),
        event.productId(),
        event.quantity());
  }
}
