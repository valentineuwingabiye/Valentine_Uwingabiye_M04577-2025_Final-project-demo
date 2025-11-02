package com.Valentine.LMS.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BorrowRequestDTO {
    private Long bookId;
    private Long memberId;
    private Long librarianId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private String status;

}

