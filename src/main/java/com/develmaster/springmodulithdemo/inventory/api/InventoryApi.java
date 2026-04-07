package com.develmaster.springmodulithdemo.inventory.api;

public interface InventoryApi {

  boolean hasSufficientStock(String productId, int quantity);
}
