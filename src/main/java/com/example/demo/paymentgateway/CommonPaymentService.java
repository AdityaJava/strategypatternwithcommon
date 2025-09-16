package com.example.demo.paymentgateway;

import org.springframework.stereotype.Service;

@Service
public class CommonPaymentService {

  public String makePyament(PaymentGateway paymentGateway) {
    System.out.println("Payment in step1");
    System.out.println(paymentGateway.calculateCommission());
    System.out.println("Payment in step2");
    return "Making payment";
  }

}
