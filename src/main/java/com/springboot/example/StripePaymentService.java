package com.springboot.example;

import org.springframework.stereotype.Service;

@Service
public class StripePaymentService implements PaymentService {

    @Override
    public void processPayment(double amount)
    {
        System.out.println("StripePayment proccessed payment or Rs."+amount);
    }
}
