package com.develmaster.springmodulithdemo.inventory;

import com.develmaster.springmodulithdemo.shared.events.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryOrderEventListener {

  private static final Logger log = LoggerFactory.getLogger(InventoryOrderEventListener.class);

  private final InventoryService inventoryService;

  public InventoryOrderEventListener(InventoryService inventoryService) {
    this.inventoryService = inventoryService;
  }

  @ApplicationModuleListener
  public void onOrderCreated(OrderCreatedEvent event) {
    log.info(
        "[inventory] Sipariş olayı alındı, stok düşülüyor: orderId={} productId={} qty={}",
        event.orderId(),
        event.productId(),
        event.quantity());
    inventoryService.deductStock(event.productId(), event.quantity());
  }
}
