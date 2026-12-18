package pe.intevex.library.infrastructure.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.intevex.library.application.BookService;
import pe.intevex.library.infrastructure.web.dto.BookResponse;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponse> findAll() {
        return bookService.findAll().stream().map(BookResponse::from).toList();
    }

    @GetMapping("/{isbn}")
    public BookResponse findByIsbn(@PathVariable String isbn) {
        return BookResponse.from(bookService.getByIsbn(isbn));
    }
}
