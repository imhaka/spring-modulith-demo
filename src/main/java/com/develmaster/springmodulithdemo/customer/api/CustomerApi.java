package com.develmaster.springmodulithdemo.customer.api;

import java.util.UUID;

public interface CustomerApi {

  boolean customerExists(UUID customerId);
}
