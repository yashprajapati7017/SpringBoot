package com.springboot.transactionpropagation.RepositoryHandling;

import com.springboot.transactionpropagation.EntityHandling.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Order, Integer> {

}
