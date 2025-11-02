package com.Valentine.LMS.controller;



import com.Valentine.LMS.entity.Member;
import com.Valentine.LMS.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/members")
public class MemberController {
    @Autowired

    public  MemberService memberService;


    @PostMapping
    public ResponseEntity<?> create(@RequestBody Member member) {
        Member m = memberService.createMember(member);
        if (m == null) return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error","Email exists or invalid input"));
        return ResponseEntity.status(HttpStatus.CREATED).body(m);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Member> m = memberService.getMemberById(id);
        if (!m.isPresent()) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Member not found"));
        return ResponseEntity.ok(m.get());
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAll() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Member member) {
        String res = memberService.updateMember(id, member);
        if ("NOT_FOUND".equals(res)) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Member not found"));
        if ("INVALID_ID".equals(res)) return ResponseEntity.badRequest().body(Map.of("error","Invalid ID"));
        return ResponseEntity.ok(Map.of("message","Updated"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        String res = memberService.deleteMember(id);
        if ("NOT_FOUND".equals(res)) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error","Member not found"));
        if ("INVALID_ID".equals(res)) return ResponseEntity.badRequest().body(Map.of("error","Invalid ID"));
        return ResponseEntity.noContent().build();
    }
}


