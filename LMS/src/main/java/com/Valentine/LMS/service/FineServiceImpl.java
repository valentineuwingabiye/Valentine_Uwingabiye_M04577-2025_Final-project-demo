package com.Valentine.LMS.service;

import com.Valentine.LMS.entity.Fine;
import com.Valentine.LMS.entity.Borrow;
import com.Valentine.LMS.entity.Member;
import com.Valentine.LMS.repository.FineRepository;
import com.Valentine.LMS.repository.BorrowRepository;
import com.Valentine.LMS.repository.MemberRepository;
import com.Valentine.LMS.service.FineService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FineServiceImpl implements FineService {

    private final FineRepository fineRepository;
    private final BorrowRepository borrowRepository;
    private final MemberRepository memberRepository;

    public FineServiceImpl(FineRepository fineRepository,
                           BorrowRepository borrowRepository,
                           MemberRepository memberRepository) {
        this.fineRepository = fineRepository;
        this.borrowRepository = borrowRepository;
        this.memberRepository = memberRepository;
    }

    @Override
    public Fine createFine(Fine fine) {
        // Validate Borrow and Member
        if (fine.getBorrow() == null || fine.getMember() == null ||
                fine.getBorrow().getBorrowId() == null || fine.getMember().getMemberId() == null) {
            throw new IllegalArgumentException("Invalid fine input: Borrow and Member are required");
        }

        Optional<Borrow> borrowOpt = borrowRepository.findById(fine.getBorrow().getBorrowId());
        Optional<Member> memberOpt = memberRepository.findById(fine.getMember().getMemberId());

        if (borrowOpt.isEmpty() || memberOpt.isEmpty()) {
            throw new IllegalArgumentException("Invalid fine input: Borrow or Member not found");
        }

        fine.setBorrow(borrowOpt.get());
        fine.setMember(memberOpt.get());

        // Default status if not provided
        if (fine.getStatus() == null) {
            fine.setStatus("unpaid");
        }

        return fineRepository.save(fine);
    }

    @Override
    public Optional<Fine> getFine(Long fineId) {
        return fineRepository.findById(fineId);
    }

    @Override
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    @Override
    public String markFinePaid(Long fineId) {
        Optional<Fine> fineOpt = fineRepository.findById(fineId);
        if (fineOpt.isPresent()) {
            Fine fine = fineOpt.get();
            fine.setStatus("paid");
            fineRepository.save(fine);
            return "Fine marked as paid";
        } else {
            return "Fine not found";
        }
    }

    @Override
    public boolean deleteFine(Long fineId) {
        Optional<Fine> fineOpt = fineRepository.findById(fineId);
        if (fineOpt.isPresent()) {
            fineRepository.delete(fineOpt.get());
            return true;
        }
        return false;
    }

}
