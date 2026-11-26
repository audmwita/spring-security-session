package com.example.securitydemo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringSecurityDemoApplication {

	private static final Logger logger = LogManager.getLogger(SpringSecurityDemoApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityDemoApplication.class, args);

		logger.info("Spring Security Demo application started successfully");
        logger.debug("This is a DEBUG message");
        logger.warn("This is a WARNING message");
        logger.error("This is an ERROR message");
	}

}
