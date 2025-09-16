package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.paymentgateway.PaymentGateway;

@RestController
@RequestMapping("/api/v1/pay")
public class PaymentController {

  private final PaymentFactory paymentFactory;

  @Autowired
  public PaymentController(PaymentFactory paymentFactory) {
    this.paymentFactory = paymentFactory;
  }

  @GetMapping
  public String makePayment(@RequestParam("pType") PaymentType paymentType) {
    PaymentGateway paymentGateway = paymentFactory.getPaymentGateway(paymentType);
    return paymentGateway.makePyament();
  }

}
