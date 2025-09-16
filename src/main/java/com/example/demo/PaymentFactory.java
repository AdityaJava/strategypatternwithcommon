package com.example.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.paymentgateway.PaymentGateway;

@Service
public class PaymentFactory {
  Map<PaymentType, PaymentGateway> map;

  @Autowired
  PaymentFactory(Set<PaymentGateway> paymentGatewaySet) {
    map = new HashMap<>();
    createMap(paymentGatewaySet);
  }

  private void createMap(Set<PaymentGateway> paymentGatewaySet) {
    for (PaymentGateway paymentGateway : paymentGatewaySet) {
      map.put(paymentGateway.getType(), paymentGateway);
    }
  }

  public PaymentGateway getPaymentGateway(PaymentType paymentType){
    return map.get(paymentType);
  }

}
