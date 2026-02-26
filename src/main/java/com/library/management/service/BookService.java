package com.library.management.service;

import com.library.management.dto.PublicationSummary;
import com.library.management.entity.Book;
import com.library.management.entity.Genre;
import com.library.management.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

//    public List<Book> addBooks(List<Book> books) {
//        return bookRepository.saveAll(books);
//    }

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book update(Long id, Book updatedBook) {
        return bookRepository.findById(id).map(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setPublication(updatedBook.getPublication());
            book.setPublicationYear(updatedBook.getPublicationYear());
            book.setAvailableCopies(updatedBook.getAvailableCopies());
            book.setGenre(updatedBook.getGenre());
            return bookRepository.save(book);
        }).orElse(null);
    }

    public List<Book> updateBulk(List<Book> updatedBooks) {
        return updatedBooks.stream()
                .map(updatedBook ->
                        bookRepository.findById(updatedBook.getId())
                                .map(book -> {
                                    book.setTitle(updatedBook.getTitle());
                                    book.setAuthor(updatedBook.getAuthor());
                                    book.setPublication(updatedBook.getPublication());
                                    book.setPublicationYear(updatedBook.getPublicationYear());
                                    book.setAvailableCopies(updatedBook.getAvailableCopies());
                                    book.setGenre(updatedBook.getGenre());
                                    return book;
                                })
                                .orElseThrow(() ->
                                        new RuntimeException("Book not found with id " + updatedBook.getId())
                                )
                )
                .toList();
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    public List<Book> findByAuthor(String author) {
        return bookRepository.findByAuthorIgnoreCase(author);
    }

    public List<Book> findByGenre(Genre genre) {
        return bookRepository.findByGenre(genre);
    }

    public List<Book> findByPublication(String publication) {
        return bookRepository.findByPublicationIgnoreCase(publication);
    }

    public long getTotalBooksByGenre(Genre genre) {
        return findByGenre(genre).size();
    }


    public PublicationSummary getPublicationSummary(String publication) {


        System.out.println("Publication received: '" + publication + "'");

        List<Object[]> result = bookRepository.getPublicationSummary(publication);

      
        if (result != null && !result.isEmpty()) {
            Object[] row = result.getFirst();
            System.out.println("Count: " + row[0] + ", Sum: " + row[1]);
        }

        PublicationSummary summary = new PublicationSummary();
        summary.setPublication(publication);

        if (result != null && !result.isEmpty()) {
            Object[] row = result.getFirst();
            summary.setTotalBooks((Long) row[0]);
            summary.setTotalAvailableCopies((Long) row[1]);
        } else {
            summary.setTotalBooks(0L);
            summary.setTotalAvailableCopies(0L);
        }

        return summary;
    }
}