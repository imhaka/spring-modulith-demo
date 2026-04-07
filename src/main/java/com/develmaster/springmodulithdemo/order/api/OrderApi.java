package com.develmaster.springmodulithdemo.order.api;

public interface OrderApi {

  OrderResult createOrder(CreateOrderCommand command);
}
