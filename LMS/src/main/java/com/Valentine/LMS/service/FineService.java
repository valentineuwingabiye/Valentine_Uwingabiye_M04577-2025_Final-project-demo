package com.Valentine.LMS.service;



import com.Valentine.LMS.entity.Fine;
import java.util.List;
import java.util.Optional;

public interface FineService {
    Fine createFine(Fine fine);              // create a new fine
    Optional<Fine> getFine(Long fineId);     // get fine by ID
    List<Fine> getAllFines();                // list all fines
    String markFinePaid(Long fineId);
    boolean deleteFine(Long fineId);
// mark fine as paid
}

