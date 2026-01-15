package com.rahul281191.introToJavaSpringBoot;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void pay() {
        System.out.println("Paying...");
    }
}
