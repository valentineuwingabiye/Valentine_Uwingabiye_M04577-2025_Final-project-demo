package com.Valentine.LMS.repository;



import com.Valentine.LMS.entity.Borrow;
import com.Valentine.LMS.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {
    List<Borrow> findByMemberMemberId(Long memberId);
    List<Borrow> findByBook_BookId(Long bookId);


}
