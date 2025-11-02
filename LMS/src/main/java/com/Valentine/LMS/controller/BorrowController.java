package com.Valentine.LMS.controller;

import com.Valentine.LMS.dto.BorrowRequestDTO;
import com.Valentine.LMS.entity.Borrow;
import com.Valentine.LMS.service.BorrowService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService){
        this.borrowService = borrowService;
    }

    // Borrow a book
    @PostMapping("/borrow")
    public ResponseEntity<?> borrowBook(@RequestBody BorrowRequestDTO request) {
        Borrow borrow = borrowService.borrowBook(
                request.getMemberId(),
                request.getBookId(),
                request.getLibrarianId(),
                request.getDueDate()
        );

        if (borrow == null)
            return ResponseEntity.badRequest().body(Map.of("error", "Cannot borrow: check member/book/copies"));

        return ResponseEntity.status(HttpStatus.CREATED).body(borrow);
    }

    // Reserve a book
    @PostMapping("/reserve")
    public ResponseEntity<?> reserveBook(@RequestBody BorrowRequestDTO request) {
        Borrow borrow = borrowService.reserveBook(
                request.getMemberId(),
                request.getBookId()
        );

        if (borrow == null)
            return ResponseEntity.badRequest().body(Map.of("error", "Cannot reserve: check member/book"));

        return ResponseEntity.status(HttpStatus.CREATED).body(borrow);
    }

    // Return a book
    @PostMapping("/return/{borrowId}")
    public ResponseEntity<?> returnBook(@PathVariable Long borrowId, @RequestBody(required=false) BorrowRequestDTO request) {
        Long librarianId = (request != null) ? request.getLibrarianId() : null;
        String res = borrowService.returnBook(borrowId, librarianId);

        if ("NOT_FOUND".equals(res))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Borrow not found"));

        if ("ALREADY_RETURNED".equals(res))
            return ResponseEntity.badRequest().body(Map.of("error","Already returned"));

        return ResponseEntity.ok(Map.of("message","Returned"));
    }

    // Get all borrows for a member
    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<Borrow>> getByMember(@PathVariable Long memberId) {
        List<Borrow> borrows = borrowService.getByMember(memberId);
        return ResponseEntity.ok(borrows);
    }

    // Get all borrows
    @GetMapping
    public ResponseEntity<List<Borrow>> getAllBorrows() {
        return ResponseEntity.ok(borrowService.getAllBorrows());
    }



    // Delete a borrow
    @DeleteMapping("/{borrowId}")
    public ResponseEntity<?> deleteBorrow(@PathVariable Long borrowId) {
        String res = borrowService.deleteBorrow(borrowId);
        if ("NOT_FOUND".equals(res))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Borrow record not found"));
        if ("INVALID_ID".equals(res))
            return ResponseEntity.badRequest().body(Map.of("error","Invalid borrow ID"));

        return ResponseEntity.noContent().build();
    }
}
