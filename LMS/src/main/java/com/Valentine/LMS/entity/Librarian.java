package com.Valentine.LMS.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Librarian {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long librarianId;
    private String name;

    @Column(unique = true)
    private String email;


    @Column(unique = true)
    private String username;
    private String password;
    private String role;

}
