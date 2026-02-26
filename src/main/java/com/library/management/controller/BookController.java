package com.library.management.controller;

import com.library.management.dto.PublicationSummary;
import com.library.management.entity.Book;
import com.library.management.entity.Genre;
import com.library.management.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }
//    @PostMapping("/bulk")
//    public ResponseEntity<List<Book>> addBooks(@RequestBody List<Book> books) {
//        return ResponseEntity.ok(bookService.addBooks(books));
//    }
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAll();

    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.update(id, book);
    }
//    @PutMapping("/bulk")
//    public List<Book> updateBooks(@RequestBody List<Book> books) {
//        return bookService.updateBulk(books);
//    }
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.delete(id);
    }

    @GetMapping("/author/{authorName}")
    public List<Book> getByAuthor(@PathVariable String authorName) {
        return bookService.findByAuthor(authorName);
    }

    @GetMapping("/genre/{genre}")
    public List<Book> getByGenre(@PathVariable Genre genre) {
        return bookService.findByGenre(genre);
    }

    @GetMapping("/publication/{publication}")
    public List<Book> getByPublication(@PathVariable String publication) {
        return bookService.findByPublication(publication);
    }

    @GetMapping("/publication/{publication}/summary")
    public PublicationSummary getPublicationSummary(@PathVariable String publication) {
        return bookService.getPublicationSummary(publication);
    }

    @GetMapping("/genre/{genre}/total")
    public long getTotalBooksByGenre(@PathVariable Genre genre) {
        return bookService.getTotalBooksByGenre(genre);
    }
}
