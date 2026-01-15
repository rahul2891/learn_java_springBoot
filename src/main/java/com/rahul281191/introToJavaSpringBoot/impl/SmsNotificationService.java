package com.rahul281191.introToJavaSpringBoot.impl;

import com.rahul281191.introToJavaSpringBoot.NotificationService;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sms sending..."+message);

    }
}
