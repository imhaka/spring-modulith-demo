package com.develmaster.springmodulithdemo.customer;

import com.develmaster.springmodulithdemo.customer.api.CustomerApi;
import jakarta.annotation.PostConstruct;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class CustomerService implements CustomerApi {

  private final Set<UUID> customers = ConcurrentHashMap.newKeySet();

  @PostConstruct
  void seedDemoCustomers() {
    customers.add(UUID.fromString("11111111-1111-1111-1111-111111111111"));
    customers.add(UUID.fromString("22222222-2222-2222-2222-222222222222"));
  }

  @Override
  public boolean customerExists(UUID customerId) {
    return customers.contains(customerId);
  }
}
