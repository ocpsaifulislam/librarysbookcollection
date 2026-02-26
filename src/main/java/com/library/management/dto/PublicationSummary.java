package com.library.management.dto;


public class PublicationSummary {
    private String publication;
    private Long totalBooks;
    private Long totalAvailableCopies;

    public PublicationSummary() {
    }

    public PublicationSummary(String publication, Long totalBooks, Long totalAvailableCopies) {
        this.publication = publication;
        this.totalBooks = totalBooks;
        this.totalAvailableCopies = totalAvailableCopies;
    }

    public String getPublication() {
        return publication;
    }

    public void setPublication(String publication) {
        this.publication = publication;
    }

    public Long getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(Long totalBooks) {
        this.totalBooks = totalBooks;
    }

    public Long getTotalAvailableCopies() {
        return totalAvailableCopies;
    }

    public void setTotalAvailableCopies(Long totalAvailableCopies) {
        this.totalAvailableCopies = totalAvailableCopies;
    }
}