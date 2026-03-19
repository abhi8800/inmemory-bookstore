package com.example.bookstore.model;

import java.math.BigDecimal;

public class Book {
  private Long id;
  private String title;
  private String author;
  private String isbn;
  private BigDecimal price;
  private int availableCopies;

  public Book() {}

  public Book(Long id,
              String title,
              String author,
              String isbn,
              BigDecimal price,
              int availableCopies) {
    this.id = id;
    this.title = title;
    this.author = author;
    this.isbn = isbn;
    this.price = price;
    this.availableCopies = availableCopies;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public String getIsbn() {
    return isbn;
  }

  public void setIsbn(String isbn) {
    this.isbn = isbn;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public int getAvailableCopies() {
    return availableCopies;
  }

  public void setAvailableCopies(int availableCopies) {
    this.availableCopies = availableCopies;
  }
}

