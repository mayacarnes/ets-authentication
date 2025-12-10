package org.example.authentication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "org.example.authentication")
public class AuthServiceApplication {
	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(AuthServiceApplication.class);
		app.setAdditionalProfiles("auth");
		app.run(args);
		System.out.println("🔐 Auth Service running on http://localhost:8083");
	}
}
