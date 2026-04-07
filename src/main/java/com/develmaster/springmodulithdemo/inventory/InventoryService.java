package com.develmaster.springmodulithdemo.inventory;

import com.develmaster.springmodulithdemo.inventory.api.InventoryApi;
import com.develmaster.springmodulithdemo.shared.DemoCatalog;
import jakarta.annotation.PostConstruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class InventoryService implements InventoryApi {

  private final Map<String, Integer> stock = new ConcurrentHashMap<>();

  @PostConstruct
  void seedDemoData() {
    stock.put("PRODUCT-1", 100);
    stock.put("PRODUCT-2", 50);
    stock.put(DemoCatalog.OUTBOX_NOTIFICATION_FAIL_SKU, 100);
  }

  @Override
  public boolean hasSufficientStock(String productId, int quantity) {
    return stock.getOrDefault(productId, 0) >= quantity;
  }

  /**
   * Stoktan düşer. Tetikleyici {@link com.develmaster.springmodulithdemo.inventory.InventoryOrderEventListener};
   * sipariş kaydıyla aynı anda değil, olay sayesinde kendi transaction’ında çalışır.
   */
  public void deductStock(String productId, int quantity) {
    stock.computeIfPresent(
        productId,
        (k, current) -> {
          int next = current - quantity;
          if (next < 0) {
            throw new IllegalStateException("Stok negatife düşemez: " + productId);
          }
          return next;
        });
  }
}
