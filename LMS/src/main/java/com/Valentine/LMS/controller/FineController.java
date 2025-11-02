package com.Valentine.LMS.controller;

import com.Valentine.LMS.entity.Fine;
import com.Valentine.LMS.service.FineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")

@RestController
@RequestMapping("/fines")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @PostMapping
    public ResponseEntity<?> createFine(@RequestBody Fine fine) {
        try {
            Fine savedFine = fineService.createFine(fine);
            return ResponseEntity.ok(savedFine);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getFine(@PathVariable Long id) {
        return fineService.getFine(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<String> markFinePaid(@PathVariable Long id) {
        String result = fineService.markFinePaid(id);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteFine(@PathVariable Long id) {
        try {
            boolean deleted = fineService.deleteFine(id);
            if (deleted) {
                return ResponseEntity.ok("{\"message\":\"Fine deleted successfully\"}");
            } else {
                return ResponseEntity.status(404).body("{\"error\":\"Fine not found\"}");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("{\"error\":\"Could not delete fine\"}");
        }
    }

}
