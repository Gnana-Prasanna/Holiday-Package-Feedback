package com.example.feedback;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HolidayPackageFeedbackApplication {

	public static void main(String[] args) {
		Logger logger =LogManager.getLogger(HolidayPackageFeedbackApplication.class);
		logger.info("Application started succesfully");
		SpringApplication.run(HolidayPackageFeedbackApplication.class, args);
	}

}
