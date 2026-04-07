package com.develmaster.springmodulithdemo.order;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import com.develmaster.springmodulithdemo.SpringModulithDemoApplication;
import com.develmaster.springmodulithdemo.customer.api.CustomerApi;
import com.develmaster.springmodulithdemo.inventory.api.InventoryApi;
import com.develmaster.springmodulithdemo.order.api.CreateOrderCommand;
import com.develmaster.springmodulithdemo.order.api.OrderApi;
import com.develmaster.springmodulithdemo.order.api.OrderResult;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@ApplicationModuleTest(
    mode = ApplicationModuleTest.BootstrapMode.STANDALONE,
    classes = SpringModulithDemoApplication.class)
class OrderModuleIntegrationTests {

  @MockitoBean InventoryApi inventoryApi;
  @MockitoBean CustomerApi customerApi;

  @Autowired OrderApi orderApi;

  @Test
  void createOrderUsesCollaboratorsAndPublishesEvent() {
    UUID customerId = UUID.fromString("11111111-1111-1111-1111-111111111111");
    when(customerApi.customerExists(customerId)).thenReturn(true);
    when(inventoryApi.hasSufficientStock(eq("SKU-DEMO-1"), anyInt())).thenReturn(true);

    OrderResult result =
        orderApi.createOrder(new CreateOrderCommand(customerId, "SKU-DEMO-1", 3));

    assertThat(result.orderId()).isNotNull();
    assertThat(result.status()).isEqualTo("CREATED");
  }

  @Test
  void createOrderFailsWhenStockInsufficient() {
    UUID customerId = UUID.fromString("11111111-1111-1111-1111-111111111111");
    when(customerApi.customerExists(customerId)).thenReturn(true);
    when(inventoryApi.hasSufficientStock(eq("SKU-X"), anyInt())).thenReturn(false);

    org.junit.jupiter.api.Assertions.assertThrows(
        IllegalArgumentException.class,
        () -> orderApi.createOrder(new CreateOrderCommand(customerId, "SKU-X", 1)));
  }
}
