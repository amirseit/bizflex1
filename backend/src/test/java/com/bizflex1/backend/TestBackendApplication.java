package com.bizflex1.backend;

import org.springframework.boot.SpringApplication;

import com.bizflex1.BackendApplication;

public class TestBackendApplication {

	public static void main(String[] args) {
		SpringApplication.from(BackendApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
