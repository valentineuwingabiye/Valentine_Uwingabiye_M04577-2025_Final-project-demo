package com.Valentine.LMS.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Fine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fineId;

    @ManyToOne @JoinColumn(name="borrow_id")
    private Borrow borrow;

    @ManyToOne @JoinColumn(name="member_id")
    private Member member;

    private Long librarianId;
    private Double amount;
    private LocalDate fineDate;
    private String status; // paid / unpaid


}

