package com.example.demo.paymentgateway;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.PaymentType;

@Service
public class APay implements PaymentGateway {

  private final CommonPaymentService commonPaymentService;

  @Autowired
  public APay(CommonPaymentService commonPaymentService) {
    this.commonPaymentService = commonPaymentService;
  }

  @Override
  public String makePyament() {
    return commonPaymentService.makePyament(this);
  }

  @Override
  public Integer calculateCommission() {
    System.out.println("Commision for APAY");
    return 10;
  }

  @Override
  public PaymentType getType() {
    return PaymentType.APAY;
  }
}
