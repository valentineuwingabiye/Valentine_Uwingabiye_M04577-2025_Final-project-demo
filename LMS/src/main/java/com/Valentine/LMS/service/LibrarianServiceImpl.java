package com.Valentine.LMS.service;

import com.Valentine.LMS.entity.Librarian;
import com.Valentine.LMS.repository.LibrarianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
public class LibrarianServiceImpl implements LibrarianService {

    @Autowired
    private LibrarianRepository librarianRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public Librarian registerLibrarian(Librarian librarian) {
        if (librarian == null || librarian.getUsername() == null || librarian.getPassword() == null) {
            return null;
        }

        if (librarianRepository.findByUsername(librarian.getUsername()).isPresent() ||
                librarianRepository.findByEmail(librarian.getEmail()).isPresent()) {
            return null; // username or email exists
        }

        if (librarian.getRole() == null) librarian.setRole("staff");
        librarian.setPassword(passwordEncoder.encode(librarian.getPassword()));

        return librarianRepository.save(librarian);
    }

    @Override
    public Optional<Librarian> login(String username, String password) {
        if (username == null || password == null) return Optional.empty();

        Optional<Librarian> librarianOpt = librarianRepository.findByUsername(username);
        if (!librarianOpt.isPresent()) return Optional.empty();

        Librarian librarian = librarianOpt.get();
        if (passwordEncoder.matches(password, librarian.getPassword())) {
            return Optional.of(librarian);
        }

        return Optional.empty();
    }

    @Override
    public Optional<Librarian> getLibrarianById(Long id) {
        if (id == null) return Optional.empty();
        return librarianRepository.findById(id);
    }
}
