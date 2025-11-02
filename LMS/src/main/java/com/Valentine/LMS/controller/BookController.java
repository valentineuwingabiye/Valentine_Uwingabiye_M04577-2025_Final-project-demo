package com.Valentine.LMS.controller;

import com.Valentine.LMS.entity.Book;
import com.Valentine.LMS.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private final BookService bookService;
    public BookController(BookService bookService){this.bookService=bookService;}

    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Book book) {
        if (book.getTitle() == null || book.getIsbn() == null) {
            return ResponseEntity.badRequest().body(Map.of("error","title and isbn required"));
        }
        Book created = bookService.addBook(book);
        if (created == null) return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error","ISBN already exists"));
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAll() { return ResponseEntity.ok(bookService.getAllBooks()); }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Optional<Book> ob = bookService.getBook(id);
        if (!ob.isPresent()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Not found"));
        return ResponseEntity.ok(ob.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Book book) {
        String res = bookService.updateBook(id, book);
        if ("NOT_FOUND".equals(res)) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Book not found"));
        return ResponseEntity.ok(Map.of("message","Updated"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        String res = bookService.deleteBookById(id);

        if ("NOT_FOUND".equals(res)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error","Book not found"));
        }

        return ResponseEntity.ok(Map.of("message","Book deleted successfully"));
    }

}

