package com.lld.payment.controller;

import com.lld.payment.properties.PaymentProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    private int counter = 0;

    @Autowired
    private PaymentProperties paymentProperties;

    @GetMapping("/details")
    public String getPaymentDetails(){
        counter++;
        return "fetched payment details and message:  "+paymentProperties.getMessage() +
                " and the counter value is "+counter;
    }
}
