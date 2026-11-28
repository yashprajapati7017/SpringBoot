package com.springboot.transactionpropagation.ControllerHandling;

import com.springboot.transactionpropagation.EntityHandling.Order;
import com.springboot.transactionpropagation.ServiceHandling.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/order")
    public ResponseEntity<String> createOrder(@RequestBody Order order) {
        orderService.Create(order);
        return ResponseEntity.status(HttpStatus.CREATED).body("Done");
    }


}
