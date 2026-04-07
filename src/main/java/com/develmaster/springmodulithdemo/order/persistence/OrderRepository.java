package com.develmaster.springmodulithdemo.order.persistence;

import com.develmaster.springmodulithdemo.order.domain.Order;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {}
