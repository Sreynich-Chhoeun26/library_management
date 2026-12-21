package com.example.library_management.service;

import com.example.library_management.entity.Book;
import com.example.library_management.entity.BorrowRecord;
import com.example.library_management.entity.Member;
import com.example.library_management.entity.User;
import com.example.library_management.repository.BookRepository;
import com.example.library_management.repository.BorrowRecordRepository;
import com.example.library_management.repository.MemberRepository;
import com.example.library_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

import java.time.LocalDate;
import java.util.List;

@Service
public class LibraryService {

    @Autowired private BookRepository bookRepository;
    @Autowired private MemberRepository memberRepository;
    @Autowired private BorrowRecordRepository borrowRecordRepository;
    @Autowired private UserRepository userRepository;

    // --- User Registration (Fixed) ---
    public void registerUser(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // Note: Use BCryptPasswordEncoder in a real app!
        user.setRole("USER");
        userRepository.save(user);
    }

    // --- Dashboard Counts ---
    public long countBooks() { return bookRepository.count(); }
    public long countMembers() { return memberRepository.count(); }
    public long countIssued() { return borrowRecordRepository.count(); }

    // --- Book Management ---
    public List<Book> findAllBooks() { return bookRepository.findAll(); }

    public void saveBook(Book book) {
        bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public Book findBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    // --- Member Management ---
    public List<Member> findAllMembers() { return memberRepository.findAll(); }

    public void saveMember(Member member) {
        memberRepository.save(member);
    }

    // ADD THIS NEW METHOD HERE
    public void deleteMember(Long id) {
        memberRepository.deleteById(id);
    }

    // --- Issue / Return Logic ---
    public List<BorrowRecord> findAllBorrowRecords() { return borrowRecordRepository.findAll(); }

    public void issueBook(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId).orElse(null);
        Member member = memberRepository.findById(memberId).orElse(null);

        if (book != null && member != null && book.getQuantity() > 0) {
            BorrowRecord record = new BorrowRecord();
            record.setBook(book);
            record.setMember(member);

            // UPDATE THIS LINE: Captures exact date and time of issue
            record.setBorrowDate(LocalDateTime.now());

            record.setStatus("BORROWED");
            borrowRecordRepository.save(record);

            book.setQuantity(book.getQuantity() - 1);
            bookRepository.save(book);
        }
    }

    public void returnBook(Long recordId) {
        BorrowRecord record = borrowRecordRepository.findById(recordId).orElse(null);

        if (record != null && "BORROWED".equals(record.getStatus())) {
            record.setStatus("RETURNED");

            // UPDATE THIS LINE: Captures exact date and time of return
            record.setReturnDate(LocalDateTime.now());

            borrowRecordRepository.save(record);

            Book book = record.getBook();
            book.setQuantity(book.getQuantity() + 1);
            bookRepository.save(book);
        }
    }
}