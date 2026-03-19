package com.example.bookstore.web;

import com.example.bookstore.dto.BookCreateRequest;
import com.example.bookstore.dto.BookUpdateRequest;
import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
  private final BookService service;

  public BookController(BookService service) {
    this.service = service;
  }

  @GetMapping
  public List<Book> list(
      @RequestParam(required = false) String title,
      @RequestParam(required = false) String author
  ) {
    return service.list(title, author);
  }

  @GetMapping("/{id}")
  public Book getById(@PathVariable long id) {
    return service.getById(id);
  }

  @PostMapping
  public ResponseEntity<Book> create(@Valid @RequestBody BookCreateRequest request) {
    Book created = service.create(request);
    URI location = ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(created.getId())
        .toUri();

    return ResponseEntity.created(location).body(created);
  }

  @PutMapping("/{id}")
  public Book update(@PathVariable long id, @Valid @RequestBody BookUpdateRequest request) {
    return service.update(id, request);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}

