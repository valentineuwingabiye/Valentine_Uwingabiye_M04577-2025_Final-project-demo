package com.Valentine.LMS.repository;

import com.Valentine.LMS.entity.Librarian;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface LibrarianRepository extends JpaRepository<Librarian, Long> {
    Optional<Librarian> findByUsername(String username); // already present
    Optional<Librarian> findByEmail(String email);       // new method for email lookup
}

