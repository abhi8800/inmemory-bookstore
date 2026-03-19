package com.example.bookstore;

import com.example.bookstore.model.Book;
import com.example.bookstore.repo.InMemoryBookRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryBookRepositoryTest {

  @Test
  void findAll_filtersByTitleAndAuthor() {
    InMemoryBookRepository repo = new InMemoryBookRepository();

    repo.create(new Book(null, "Clean Code", "Robert C. Martin", "isbn-1", new BigDecimal("39.99"), 10));
    repo.create(new Book(null, "Effective Java", "Joshua Bloch", "isbn-2", new BigDecimal("45.00"), 8));

    List<Book> results = repo.findAll("clean", "martin");

    assertEquals(1, results.size());
    assertTrue(results.get(0).getTitle().toLowerCase().contains("clean"));
    assertTrue(results.get(0).getAuthor().toLowerCase().contains("martin"));
  }
}

