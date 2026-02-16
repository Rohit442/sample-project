package com.example.demo;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
// import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
// import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
// @SpringBootApplication(exclude = {
// DataSourceAutoConfiguration.class,
// HibernateJpaAutoConfiguration.class
// })
@RestController
public class DemoApplication {

	// test
	@GetMapping("/")
	public String home() {
		return "Spring is here!";
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}
}
