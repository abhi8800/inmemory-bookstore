package com.example.bookstore.config;

import com.example.bookstore.dto.BookCreateRequest;
import com.example.bookstore.service.BookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class SeedData {
  @Bean
  CommandLineRunner loadInitialBooks(BookService bookService) {
    return args -> {
      bookService.create(new BookCreateRequest(
          "Clean Code",
          "Robert C. Martin",
          "9780132350884",
          new BigDecimal("39.99"),
          10
      ));

      bookService.create(new BookCreateRequest(
          "Effective Java",
          "Joshua Bloch",
          "9780134685991",
          new BigDecimal("45.00"),
          8
      ));

      bookService.create(new BookCreateRequest(
          "Design Patterns",
          "Erich Gamma et al.",
          "9780201633610",
          new BigDecimal("55.50"),
          5
      ));
    };
  }
}

