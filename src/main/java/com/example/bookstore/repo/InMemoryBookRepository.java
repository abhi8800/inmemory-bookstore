package com.example.bookstore.repo;

import com.example.bookstore.model.Book;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryBookRepository implements BookRepository {
  private final ConcurrentMap<Long, Book> store = new ConcurrentHashMap<>();
  private final AtomicLong idSequence = new AtomicLong(0);

  @Override
  public List<Book> findAll(String title, String author) {
    String titleQuery = title == null ? null : title.trim().toLowerCase();
    String authorQuery = author == null ? null : author.trim().toLowerCase();

    return store.values().stream()
        .filter(b -> matches(b.getTitle(), titleQuery))
        .filter(b -> matches(b.getAuthor(), authorQuery))
        .sorted(Comparator.comparing(Book::getId))
        .toList();
  }

  private boolean matches(String fieldValue, String query) {
    if (query == null || query.isEmpty()) return true;
    if (fieldValue == null) return false;
    return fieldValue.toLowerCase().contains(query);
  }

  @Override
  public Optional<Book> findById(long id) {
    return Optional.ofNullable(store.get(id));
  }

  @Override
  public Book create(Book book) {
    long id = idSequence.incrementAndGet();
    book.setId(id);
    store.put(id, book);
    return book;
  }

  @Override
  public Book update(long id, Book book) {
    if (!store.containsKey(id)) {
      return null;
    }
    book.setId(id);
    store.put(id, book);
    return book;
  }

  @Override
  public boolean deleteById(long id) {
    return store.remove(id) != null;
  }
}

