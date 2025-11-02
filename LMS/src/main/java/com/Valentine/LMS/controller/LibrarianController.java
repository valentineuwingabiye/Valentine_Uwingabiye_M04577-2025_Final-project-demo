package com.Valentine.LMS.controller;

import com.Valentine.LMS.entity.Librarian;
import com.Valentine.LMS.service.LibrarianService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;


@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/librarians")
public class LibrarianController {

    private final LibrarianService librarianService;

    public LibrarianController(LibrarianService librarianService){
        this.librarianService = librarianService;
    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Librarian librarian) {
        Librarian registered = librarianService.registerLibrarian(librarian);
        if (registered == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "Username or email already exists or invalid input"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(registered);
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username and password are required"));
        }

        Optional<Librarian> librarian = librarianService.login(username, password);
        if (!librarian.isPresent()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid username or password"));
        }

        return ResponseEntity.ok(librarian.get());
    }

    // GET LIBRARIAN BY ID (optional)
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Librarian> librarian = librarianService.getLibrarianById(id);
        if (!librarian.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Librarian not found"));
        }
        return ResponseEntity.ok(librarian.get());
    }
}
