package com.priyanshu4061.BookyourAppointment.AppiDoct;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@OpenAPIDefinition(
		info = @Info(
				title = "AppiDoct Rest Api",
				description = "You can book your appointment with doctors freely",
				version = "v1",
				contact = @Contact(
						name = "Priyanshu Kumar",
						email = "priyanshu4061@gmail.com"
				)
		)
)


@SpringBootApplication
public class AppiDoctApplication {
	public static void main(String[] args) {
		SpringApplication.run(AppiDoctApplication.class, args);
	}
}
