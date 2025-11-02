package com.Valentine.LMS.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;
    private String title;
    private String author;
    private String publisher;
    private String category;

    @Column(unique = true)
    private String isbn;
    private Integer yearPublished;
    private Integer copiesAvailable = 1;
    private Long librarianId; // who added

}

