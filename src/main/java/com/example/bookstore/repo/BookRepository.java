package com.example.bookstore.repo;

import com.example.bookstore.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
  List<Book> findAll(String title, String author);

  Optional<Book> findById(long id);

  Book create(Book book);

  Book update(long id, Book book);

  boolean deleteById(long id);
}

