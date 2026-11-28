package com.springboot.transactionpropagation.ServiceHandling;

import com.springboot.transactionpropagation.EntityHandling.Order;
import com.springboot.transactionpropagation.RepositoryHandling.OrderRepo;
import com.springboot.transactionpropagation.RepositoryHandling.PaymentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private OrderRepo orderRepo;
    private PaymentService paymentService;

    public OrderService(OrderRepo orderRepo,PaymentService paymentService) {
        this.orderRepo = orderRepo;
        this.paymentService = paymentService;
    }

    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.REPEATABLE_READ)
    public void Create(Order order) {
        orderRepo.save(order);
        paymentService.Create(order.getId(),order.getPrice());
        //throw new RuntimeException("Order Crased");
    }

}
