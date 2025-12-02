package com.ecommerce.Ecommerce_Project.repository;

import com.ecommerce.Ecommerce_Project.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order,Long> {
}
