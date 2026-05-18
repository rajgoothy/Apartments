package com.apartments;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class ApartmentsApplication {


	@PostConstruct
	void started(){
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
		TimeZone tz = TimeZone.getTimeZone("Asia/Kolkata");

		System.out.println("Time Zone ID: " + tz.getID());
		System.out.println("Display Name: " + tz.getDisplayName());
	}

	public static void main(String[] args) {
		SpringApplication.run(ApartmentsApplication.class, args);
		System.out.println("Start of apartment Application");

	}

}
