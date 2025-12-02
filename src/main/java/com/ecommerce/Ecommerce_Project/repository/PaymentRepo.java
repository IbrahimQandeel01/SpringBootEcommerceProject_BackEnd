package com.ecommerce.Ecommerce_Project.repository;

import com.ecommerce.Ecommerce_Project.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository<Payment,Long> {
}
