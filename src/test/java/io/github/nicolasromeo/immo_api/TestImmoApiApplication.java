package io.github.nicolasromeo.immo_api;

import org.springframework.boot.SpringApplication;

public class TestImmoApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(ImmoApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
