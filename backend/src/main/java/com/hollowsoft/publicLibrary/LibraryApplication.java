package com.hollowsoft.publicLibrary;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication(exclude = {
    org.springdoc.core.configuration.SpringDocHateoasConfiguration.class
})
@Slf4j
public class LibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryApplication.class, args);
	}

	@Bean
	public CommandLineRunner init() {
		
		return args -> {
			log.info("Library application started successfully.");
		};
	}

}
