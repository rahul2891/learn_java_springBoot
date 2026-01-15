package com.rahul281191.introToJavaSpringBoot.impl;

import com.rahul281191.introToJavaSpringBoot.NotificationService;
import org.springframework.stereotype.Component;


@Component
public class EmailNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("Email sending..."+message);
    }
}
