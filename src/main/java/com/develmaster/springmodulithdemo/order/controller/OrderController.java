package com.develmaster.springmodulithdemo.order.controller;

import com.develmaster.springmodulithdemo.order.api.CreateOrderCommand;
import com.develmaster.springmodulithdemo.order.api.OrderApi;
import com.develmaster.springmodulithdemo.order.api.OrderResult;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

  private final OrderApi orderApi;

  public OrderController(OrderApi orderApi) {
    this.orderApi = orderApi;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  OrderResult create(@RequestBody CreateOrderCommand command) {
    return orderApi.createOrder(command);
  }
}
