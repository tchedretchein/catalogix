package com.assiyeye.catalogix;

import org.springframework.boot.SpringApplication;

public class TestCatalogixApplication {

	public static void main(String[] args) {
		SpringApplication.from(CatalogixApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
