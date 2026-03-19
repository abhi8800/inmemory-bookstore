package com.example.bookstore.exception;

public class BookNotFoundException extends RuntimeException {
  public BookNotFoundException(long id) {
    super("Book not found for id=" + id);
  }
}

