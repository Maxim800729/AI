package com.example.bookhub.repo;
import com.example.bookhub.entity.Book;
import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface BookRepository extends JpaRepository<Book, Long> {
  Page<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String t, String a, Pageable p);
}
