package com.springboot.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ExampleApplication {

	public static void main(String[] args) {

/*
//		SpringApplication.run(ExampleApplication.class, args);

		//Constructor Injection
		var orderService=new OrderService(new StripePaymentService());
		orderService.placeOrder();

		orderService=new OrderService(new PayPalPaymentService());
		orderService.placeOrder();

		//Setter injection
		orderService.setPaymentService(new PayPalPaymentService());
		orderService.placeOrder();
*/
		ApplicationContext context=SpringApplication.run(ExampleApplication.class, args);
		var orderService=context.getBean(OrderService.class);
		orderService.placeOrder();
	}

}
