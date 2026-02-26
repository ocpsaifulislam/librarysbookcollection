package com.library.management.entity;


import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private String publication;

    @Column(nullable = false)
    private int publicationYear;

    @Column(nullable = false)
    private int availableCopies;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Genre genre;
}
