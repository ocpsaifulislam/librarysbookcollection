package com.library.management.repository;

import com.library.management.entity.Book;
import com.library.management.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAuthorIgnoreCase(String author);

    List<Book> findByGenre(Genre genre);

    List<Book> findByPublicationIgnoreCase(String publication);

    @Query("SELECT COUNT(b), COALESCE(SUM(b.availableCopies), 0) " +
            "FROM Book b WHERE LOWER(b.publication) = LOWER(:publication)")
    List<Object[]> getPublicationSummary(@Param("publication") String publication);

}
