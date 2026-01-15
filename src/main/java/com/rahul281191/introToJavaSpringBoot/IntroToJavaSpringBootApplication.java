package com.rahul281191.introToJavaSpringBoot;

import com.rahul281191.introToJavaSpringBoot.impl.EmailNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroToJavaSpringBootApplication implements CommandLineRunner {

	@Autowired
	NotificationService notificationServiceObj;

	public static void main(String[] args) {
		SpringApplication.run(IntroToJavaSpringBootApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		 notificationServiceObj = new EmailNotificationService();

		notificationServiceObj.send("Hello");
	}
}
