package com.example.demo.paymentgateway;

import org.springframework.stereotype.Service;

import com.example.demo.PaymentType;

@Service
public class Gpay implements PaymentGateway {
  private final CommonPaymentService commonPaymentService;

  public Gpay(CommonPaymentService commonPaymentService) {
    this.commonPaymentService = commonPaymentService;
  }

  @Override
  public String makePyament() {
    return commonPaymentService.makePyament(this);
  }

  @Override
  public Integer calculateCommission() {
    System.out.println("Commision for GPAY");
    return 20;
  }

  @Override
  public PaymentType getType() {
    return PaymentType.GPAY;
  }

}