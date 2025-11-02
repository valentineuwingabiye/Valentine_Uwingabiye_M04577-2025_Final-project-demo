package com.Valentine.LMS.service;
import com.Valentine.LMS.entity.Book;
import com.Valentine.LMS.entity.Borrow;
import com.Valentine.LMS.repository.BookRepository;
import com.Valentine.LMS.repository.BorrowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class BookServiceImpl implements BookService {
    @Autowired
    public BookRepository bookRepository;
    @Autowired
    public BorrowRepository borrowRepository;

    @Override
    public Book addBook(Book book) {
        if (book.getIsbn() != null && bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            return null; // caller will check and respond
        }
        if (book.getCopiesAvailable() == null) book.setCopiesAvailable(1);
        return bookRepository.save(book);
    }

    @Override public Optional<Book> getBook(Long id)
    { return bookRepository.findById(id); }

    @Override public List<Book> getAllBooks(){
        return bookRepository.findAll(); }

    @Override
    public String updateBook(Long id, Book book) {
        Optional<Book> existing = bookRepository.findById(id);
        if (!existing.isPresent()) return "NOT_FOUND";
        Book e = existing.get();
        if (book.getTitle()!=null) e.setTitle(book.getTitle());
        if (book.getAuthor()!=null) e.setAuthor(book.getAuthor());
        if (book.getPublisher()!=null) e.setPublisher(book.getPublisher());
        if (book.getCategory()!=null) e.setCategory(book.getCategory());
        if (book.getIsbn()!=null) e.setIsbn(book.getIsbn());
        if (book.getYearPublished()!=null) e.setYearPublished(book.getYearPublished());
        if (book.getCopiesAvailable()!=null) e.setCopiesAvailable(book.getCopiesAvailable());
        bookRepository.save(e);
        return "book updated successfully";
    }

    // BookServiceImpl.java
    @Override
    public String deleteBookById(Long id) {
        Optional<Book> existing = bookRepository.findById(id);
        if (!existing.isPresent()) return "NOT_FOUND";

        Book book = existing.get();

        // Delete all borrow records for this book first
        List<Borrow> borrows = borrowRepository.findByBook_BookId(book.getBookId());
        borrowRepository.deleteAll(borrows);

        // Now delete the book
        bookRepository.delete(book);

        return "Book deleted successfully";
    }

}

