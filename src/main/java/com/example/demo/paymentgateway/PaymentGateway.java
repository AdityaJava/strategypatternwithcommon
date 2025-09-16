package com.example.demo.paymentgateway;

import com.example.demo.PaymentType;

public interface PaymentGateway {

  String makePyament();

  Integer calculateCommission();

  PaymentType getType();
}
