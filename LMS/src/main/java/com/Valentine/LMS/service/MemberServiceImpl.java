package com.Valentine.LMS.service;


import com.Valentine.LMS.entity.Member;
import com.Valentine.LMS.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class MemberServiceImpl implements MemberService {
    @Autowired

    public  MemberRepository memberRepository;



    @Override
    public Member createMember(Member member) {
        if (member == null || member.getFullName() == null || member.getEmail() == null) {
            return null; // invalid
        }
        if (memberRepository.findByEmail(member.getEmail()).isPresent()) {
            return null; // email exists
        }
        if (member.getStatus() == null) member.setStatus("active");
        return memberRepository.save(member);
    }

    @Override
    public Optional<Member> getMemberById(Long id) {
        if (id == null) return Optional.empty();
        return memberRepository.findById(id);
    }

    @Override
    public Optional<Member> getMemberByEmail(String email) {
        if (email == null) return Optional.empty();
        return memberRepository.findByEmail(email);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public String updateMember(Long id, Member member) {
        if (id == null) return "INVALID_ID";
        Optional<Member> existingOpt = memberRepository.findById(id);
        if (!existingOpt.isPresent()) return "NOT_FOUND";

        Member existing = existingOpt.get();
        if (member.getFullName() != null) existing.setFullName(member.getFullName());
        if (member.getEmail() != null) existing.setEmail(member.getEmail());
        if (member.getPhone() != null) existing.setPhone(member.getPhone());
        if (member.getAddress() != null) existing.setAddress(member.getAddress());
        if (member.getStatus() != null) existing.setStatus(member.getStatus());

        memberRepository.save(existing);
        return "OK";
    }

    @Override
    public String deleteMember(Long id) {
        if (id == null) return "INVALID_ID";
        Optional<Member> existingOpt = memberRepository.findById(id);
        if (!existingOpt.isPresent()) return "NOT_FOUND";
        memberRepository.deleteById(id);
        return "OK";
    }
}

