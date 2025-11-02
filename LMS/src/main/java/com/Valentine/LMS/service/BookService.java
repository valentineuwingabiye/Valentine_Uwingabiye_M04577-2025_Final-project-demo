package com.Valentine.LMS.service;
import com.Valentine.LMS.entity.Book;

import java.util.List;
import java.util.Optional;
public interface BookService {
    Book addBook(Book book);
    Optional<Book> getBook(Long id);
    List<Book> getAllBooks();
    String updateBook(Long id, Book book);
    String deleteBookById(Long id);
    // BookService.java

}

