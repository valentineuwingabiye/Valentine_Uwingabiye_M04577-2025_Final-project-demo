package com.Valentine.LMS.service;
import com.Valentine.LMS.entity.Borrow;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BorrowService {
    Borrow borrowBook(Long memberId, Long bookId, Long librarianId, LocalDate dueDate);
    Borrow reserveBook(Long memberId, Long bookId);
    String returnBook(Long borrowId, Long librarianId);
    List<Borrow> getByMember(Long memberId);

    Optional<Borrow> getBorrowById(Long borrowId);
    String deleteBorrow(Long borrowId);
    List<Borrow> getAllBorrows();
}


