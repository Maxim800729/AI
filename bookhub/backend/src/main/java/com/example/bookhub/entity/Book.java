package com.example.bookhub.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "book") // имя таблицы совпадает с data.sql: INSERT INTO book (...)
public class Book {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) // авто-инкремент в H2/PostgreSQL
  private Long id;

  @NotBlank(message = "Title is required")
  @Column(name = "title", nullable = false)
  private String title;

  @NotBlank(message = "Author is required")
  @Column(name = "author", nullable = false)
  private String author;

  @NotNull(message = "Price is required")
  @PositiveOrZero(message = "Price must be >= 0")
  @Column(name = "price", precision = 38, scale = 2)
  private BigDecimal price;

  public Book() {
  }

  public Book(String title, String author, BigDecimal price) {
    this.title = title;
    this.author = author;
    this.price = price;
  }

  public Book(Long id, String title, String author, BigDecimal price) {
    this.id = id;
    this.title = title;
    this.author = author;
    this.price = price;
  }

  // Getters / Setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }

  public String getAuthor() { return author; }
  public void setAuthor(String author) { this.author = author; }

  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }

  // equals/hashCode по id
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Book)) return false;
    Book book = (Book) o;
    return id != null && id.equals(book.id);
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }

  @Override
  public String toString() {
    return "Book{" +
            "id=" + id +
            ", title='" + title + '\'' +
            ", author='" + author + '\'' +
            ", price=" + price +
            '}';
  }
}
