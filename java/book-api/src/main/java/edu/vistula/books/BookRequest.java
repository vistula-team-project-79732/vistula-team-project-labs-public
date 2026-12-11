package edu.vistula.books;

public record BookRequest(String title, String description, String isbn, Long authorId) {}
