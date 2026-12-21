package com.example.library_management.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class BorrowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    // Updated to LocalDateTime to capture both Date and Time
    private LocalDateTime borrowDate;
    private LocalDateTime returnDate;

    // Status of the borrowed book (e.g., "BORROWED", "RETURNED")
    private String status;
}