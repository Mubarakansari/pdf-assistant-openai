package com.pdfassistant;

import org.springframework.boot.SpringApplication;

public class TestPdfassistantApplication {

	public static void main(String[] args) {
		SpringApplication.from(PdfassistantApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
