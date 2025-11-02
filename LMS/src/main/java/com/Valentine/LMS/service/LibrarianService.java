package com.Valentine.LMS.service;



import com.Valentine.LMS.entity.Librarian;
import java.util.Optional;

public interface LibrarianService {
    Librarian registerLibrarian(Librarian librarian);          // register new librarian
    Optional<Librarian> login(String username, String password); // login
    Optional<Librarian> getLibrarianById(Long id);            // get librarian by ID
}


