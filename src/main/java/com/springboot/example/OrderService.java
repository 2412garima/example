package com.springboot.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {


    PaymentService paymentService;

    public OrderService() {
    }

    @Autowired
    //Constructor Injection
    public OrderService(PaymentService paymentService)
    {
        this.paymentService=paymentService;
   }

    public void placeOrder()
    {
        //tightly coupled
//  var paymentService=new StripePaymentService();
    paymentService.processPayment(1000);
    }

    public PaymentService getPaymentService() {
        return paymentService;
    }

    //Setter injection
    public void setPaymentService(PaymentService paymentService) {
        System.out.println("setter");
        this.paymentService = paymentService;
    }

}
