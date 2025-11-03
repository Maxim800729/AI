package com.example.bookhub.web;
import com.example.bookhub.dto.*; import com.example.bookhub.service.BookService;
import io.swagger.v3.oas.annotations.tags.Tag; import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/books") @Tag(name="Books",description="CRUD for books")
public class BookController {
  private final BookService service;
  public BookController(BookService service){this.service=service;}
  @GetMapping public PageResponse<BookResponse> list(@RequestParam(defaultValue="") String q,
    @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size,
    @RequestParam(defaultValue="id") String sort, @RequestParam(defaultValue="asc") String dir){
    return service.list(q,page,size,sort,dir);
  }
  @GetMapping("/{id}") public BookResponse get(@PathVariable Long id){return service.get(id);}
  @PostMapping public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest req){
    return ResponseEntity.ok(service.create(req));
  }
  @PutMapping("/{id}") public BookResponse update(@PathVariable Long id, @Valid @RequestBody BookRequest req){
    return service.update(id, req);
  }
  @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){
    service.delete(id); return ResponseEntity.noContent().build();
  }
}
