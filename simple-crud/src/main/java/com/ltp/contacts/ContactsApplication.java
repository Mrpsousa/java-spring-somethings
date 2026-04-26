package com.ltp.contacts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication marks this as the main Spring Boot class.
// It enables three things at once:
//   - auto-configuration: Spring sets up sensible defaults automatically
//   - component scanning: Spring finds all @Controller, @Service, @Repository classes in this package
//   - configuration support: allows reading settings from application.properties
@SpringBootApplication
public class ContactsApplication {

	// This is the entry point of the application — it runs first when you start the app.
	// SpringApplication.run() starts the embedded Tomcat server and initializes the Spring context.
	public static void main(String[] args) {
		SpringApplication.run(ContactsApplication.class, args);
	}

}
