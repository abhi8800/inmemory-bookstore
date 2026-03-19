package com.example.bookstore.service;

import com.example.bookstore.dto.BookCreateRequest;
import com.example.bookstore.dto.BookUpdateRequest;
import com.example.bookstore.exception.BookNotFoundException;
import com.example.bookstore.model.Book;
import com.example.bookstore.repo.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
  private final BookRepository repository;

  public BookService(BookRepository repository) {
    this.repository = repository;
  }

  public List<Book> list(String title, String author) {
    return repository.findAll(title, author);
  }

  public Book getById(long id) {
    return repository.findById(id)
        .orElseThrow(() -> new BookNotFoundException(id));
  }

  public Book create(BookCreateRequest request) {
    Book book = new Book(
        null,
        request.title(),
        request.author(),
        request.isbn(),
        request.price(),
        request.availableCopies()
    );
    return repository.create(book);
  }

  public Book update(long id, BookUpdateRequest request) {
    Book book = new Book(
        id,
        request.title(),
        request.author(),
        request.isbn(),
        request.price(),
        request.availableCopies()
    );

    Book updated = repository.update(id, book);
    if (updated == null) {
      throw new BookNotFoundException(id);
    }
    return updated;
  }

  public void delete(long id) {
    boolean deleted = repository.deleteById(id);
    if (!deleted) {
      throw new BookNotFoundException(id);
    }
  }
}

