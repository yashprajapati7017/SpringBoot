package com.springboot.transactionpropagation.ServiceHandling;

import com.springboot.transactionpropagation.EntityHandling.Payment;
import com.springboot.transactionpropagation.RepositoryHandling.PaymentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class PaymentService {

    private PaymentRepo paymentRepo;

    public PaymentService(PaymentRepo paymentRepo) {
        this.paymentRepo = paymentRepo;
    }

//    @Transactional(propagation = Propagation.REQUIRED)
//    @Transactional(propagation = Propagation.MANDATORY)
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void Create(int orderId, BigDecimal price){

        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setPrice(price);
        payment.setSuccess(true);

        paymentRepo.save(payment);

//        throw new RuntimeException("System is Crease");

    }

}
