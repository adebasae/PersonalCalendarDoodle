package com.plexus.doodle.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("Calendar API - Mini Doodle").version("1.0.0")
				.description(
						"REST API for managing availability and scheduling meetings with a hexagonal architecture. "
								+ "This system allows users to manage their time slots, create meetings, and "
								+ "check availability across different time ranges.")
				.contact(new Contact().name("Adrian Debasa Estrada").email("debasa1990@gmail.com"))
				.license(new License().name("Apache 2.0").url("https://www.apache.org/licenses/LICENSE-2.0.html")));
	}
}
