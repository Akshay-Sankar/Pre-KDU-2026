package com.bookInventory.book;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BookApplication
{

	public static void main(String[] args)
	{
		ApplicationContext context = SpringApplication.run(BookApplication.class, args);
	}

	// iwr http://localhost:8080 --> General information [or curl.exe http://localhost:8080]

	// $base = "http://localhost:8080"
	// Invoke-RestMethod "$base/api/books" -Method POST -ContentType "application/json" -Body (@{title="Clean Code";author="Robert C. Martin";price=499.99} | ConvertTo-Json)
	// Invoke-RestMethod "$base/api/books/1"


	// Tests
	// [Testing for book not found] Invoke-RestMethod "$base/api/books" -Method POST -ContentType "application/json" -Body (@{title="Only Title"} | ConvertTo-Json)



}
