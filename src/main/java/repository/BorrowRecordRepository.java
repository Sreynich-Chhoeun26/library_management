package com.example.library_management.repository;

import com.example.library_management.entity.Book;
import com.example.library_management.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    // Add this method to find history by Book
    List<BorrowRecord> findByBook(Book book);
}