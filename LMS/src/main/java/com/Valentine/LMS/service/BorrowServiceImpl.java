package com.Valentine.LMS.service;

import com.Valentine.LMS.entity.Borrow;
import com.Valentine.LMS.entity.Book;
import com.Valentine.LMS.entity.Member;
import com.Valentine.LMS.repository.BorrowRepository;
import com.Valentine.LMS.repository.BookRepository;
import com.Valentine.LMS.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public BorrowServiceImpl(BorrowRepository borrowRepository,
                             BookRepository bookRepository,
                             MemberRepository memberRepository) {
        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public Borrow borrowBook(Long memberId, Long bookId, Long librarianId, LocalDate dueDate) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        Optional<Member> memberOpt = memberRepository.findById(memberId);

        if (!bookOpt.isPresent() || !memberOpt.isPresent()) return null;

        Book book = bookOpt.get();
        if (book.getCopiesAvailable() <= 0) return null;

        Borrow borrow = new Borrow();
        borrow.setBook(book);
        borrow.setMember(memberOpt.get());
        borrow.setLibrarianId(librarianId);
        borrow.setBorrowDate(LocalDate.now());
        borrow.setDueDate(dueDate);
        borrow.setStatus("borrowed");

        book.setCopiesAvailable(book.getCopiesAvailable() - 1);
        bookRepository.save(book);

        return borrowRepository.save(borrow);
    }

    @Override
    public Borrow reserveBook(Long memberId, Long bookId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        Optional<Member> memberOpt = memberRepository.findById(memberId);

        if (!bookOpt.isPresent() || !memberOpt.isPresent()) return null;

        Borrow borrow = new Borrow();
        borrow.setBook(bookOpt.get());
        borrow.setMember(memberOpt.get());
        borrow.setBorrowDate(LocalDate.now());
        borrow.setDueDate(LocalDate.now().plusDays(14));
        borrow.setStatus("reserved");

        return borrowRepository.save(borrow);
    }

    @Override
    public String returnBook(Long borrowId, Long librarianId) {
        Optional<Borrow> borrowOpt = borrowRepository.findById(borrowId);
        if (!borrowOpt.isPresent()) return "NOT_FOUND";

        Borrow borrow = borrowOpt.get();
        if ("returned".equalsIgnoreCase(borrow.getStatus())) return "ALREADY_RETURNED";

        borrow.setReturnDate(LocalDate.now());
        borrow.setStatus("returned");
        borrow.setLibrarianId(librarianId);

        Book book = borrow.getBook();
        book.setCopiesAvailable(book.getCopiesAvailable() + 1);
        bookRepository.save(book);

        borrowRepository.save(borrow);
        return "OK";
    }

    @Override
    public List<Borrow> getByMember(Long memberId) {
        return borrowRepository.findByMemberMemberId(memberId);
    }


    @Override
    public Optional<Borrow> getBorrowById(Long borrowId) {
        if (borrowId == null) return Optional.empty();
        return borrowRepository.findById(borrowId);
    }

    @Override
    public String deleteBorrow(Long borrowId) {
        if (borrowId == null) return "INVALID_ID";
        Optional<Borrow> borrowOpt = borrowRepository.findById(borrowId);
        if (!borrowOpt.isPresent()) return "NOT_FOUND";

        Borrow borrow = borrowOpt.get();
        // If the borrow is not returned, restore book copies
        if (!"returned".equalsIgnoreCase(borrow.getStatus())) {
            Book book = borrow.getBook();
            book.setCopiesAvailable(book.getCopiesAvailable() + 1);
            bookRepository.save(book);
        }

        borrowRepository.deleteById(borrowId);
        return "OK";
    }

    @Override
    public List<Borrow> getAllBorrows() {
        return borrowRepository.findAll();
    }

}
