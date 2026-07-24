package rest;

import clients.AuthorFeignClient;
import db.Book;
import dtos.AuthorDto;
import dtos.BookAuthorResumenDto;
import repos.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository bookRepository;
    private final AuthorFeignClient authorFeignClient;

    public BookController(BookRepository bookRepository, AuthorFeignClient authorFeignClient) {
        this.bookRepository = bookRepository;
        this.authorFeignClient = authorFeignClient;
    }

    @GetMapping
    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/resumen")
    public ResponseEntity<BookAuthorResumenDto> getResumenById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(book -> {
                    AuthorDto author = null;
                    try {
                        author = authorFeignClient.getById(book.getAuthorId());
                    } catch (Exception ignored) {}

                    BookAuthorResumenDto dto = new BookAuthorResumenDto(
                            book.getId(),
                            book.getIsbn(),
                            book.getTitle(),
                            book.getPrice(),
                            author
                    );

                    return ResponseEntity.ok(dto);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        Book saved = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
