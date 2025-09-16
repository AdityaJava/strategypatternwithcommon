package com.example.demo.paymentgateway;

import org.springframework.stereotype.Service;

import com.example.demo.PaymentType;

@Service
public class PPay implements PaymentGateway {

  private final CommonPaymentService commonPaymentService;

  public PPay(CommonPaymentService commonPaymentService) {
    this.commonPaymentService = commonPaymentService;
  }

  @Override
  public String makePyament() {
    return commonPaymentService.makePyament(this);
  }

  @Override
  public Integer calculateCommission() {
    System.out.println("Commision for PPAY");
    return 0;
  }

  @Override
  public PaymentType getType() {
    return PaymentType.PPAY;
  }
}
