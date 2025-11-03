package com.example.bookhub.service;
import com.example.bookhub.dto.*; import com.example.bookhub.entity.Book; import com.example.bookhub.repo.BookRepository;
import org.springframework.data.domain.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service @Transactional
public class BookService {
  private final BookRepository repo;
  public BookService(BookRepository repo){this.repo=repo;}
  public PageResponse<BookResponse> list(String q, int page, int size, String sort, String dir){
    Sort.Direction d = "desc".equalsIgnoreCase(dir)? Sort.Direction.DESC: Sort.Direction.ASC;
    Pageable pageable = PageRequest.of(Math.max(0,page), size, Sort.by(d, sort));
    Page<Book> p = (q==null || q.isBlank())? repo.findAll(pageable):
        repo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(q,q,pageable);
    return new PageResponse<>(p.map(this::toDto).getContent(), p.getNumber(), p.getSize(), p.getTotalElements(), p.getTotalPages());
  }
  public BookResponse get(Long id){ return toDto(repo.findById(id).orElseThrow()); }
  public BookResponse create(BookRequest r){ return toDto(repo.save(new Book(r.title(), r.author(), r.price()))); }
  public BookResponse update(Long id, BookRequest r){
    Book b = repo.findById(id).orElseThrow();
    b.setTitle(r.title()); b.setAuthor(r.author()); b.setPrice(r.price());
    return toDto(repo.save(b));
  }
  public void delete(Long id){ repo.deleteById(id); }
  private BookResponse toDto(Book b){ return new BookResponse(b.getId(), b.getTitle(), b.getAuthor(), b.getPrice()); }
}
