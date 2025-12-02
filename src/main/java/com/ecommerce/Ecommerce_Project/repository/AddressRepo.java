package com.ecommerce.Ecommerce_Project.repository;

import com.ecommerce.Ecommerce_Project.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepo extends JpaRepository<Address, Long> {

    @Query("SELECT a FROM Address a JOIN a.user u WHERE u.userId = ?1")
    List<Address> findByUserId(Long userId);
}
