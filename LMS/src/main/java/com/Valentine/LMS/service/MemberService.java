package com.Valentine.LMS.service;




import com.Valentine.LMS.entity.Member;

import java.util.List;
import java.util.Optional;

public interface MemberService {
    Member createMember(Member member);             // create new member
    Optional<Member> getMemberById(Long id);        // get member by ID
    Optional<Member> getMemberByEmail(String email);// get by email
    List<Member> getAllMembers();                   // list all members
    String updateMember(Long id, Member member);    // update member info
    String deleteMember(Long id);                   // delete member
}

