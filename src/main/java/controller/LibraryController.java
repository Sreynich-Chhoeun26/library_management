package com.example.library_management.controller;

import com.example.library_management.entity.Book;
import com.example.library_management.entity.BorrowRecord;
import com.example.library_management.entity.Member;
import com.example.library_management.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class LibraryController {

    @Autowired
    private LibraryService service;

    // --- Login & Registration ---

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String username, @RequestParam String password) {
        service.registerUser(username, password);
        return "redirect:/login";
    }

    // --- Dashboard ---

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication auth) {
        // Overview Cards
        model.addAttribute("totalBooks", service.countBooks());
        model.addAttribute("activeMembers", service.countMembers());
        model.addAttribute("activeIssues", service.countIssued());

        // Lists for Tables
        model.addAttribute("books", service.findAllBooks());
        model.addAttribute("members", service.findAllMembers());
        model.addAttribute("transactions", service.findAllBorrowRecords());

        // User Info
        if (auth != null) {
            model.addAttribute("username", auth.getName());
            model.addAttribute("isAdmin", auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ADMIN")));
        }

        return "dashboard";
    }

    // --- Book Actions ---

    @PostMapping("/books/add")
    public String addBook(@ModelAttribute Book book) {
        service.saveBook(book);
        return "redirect:/dashboard";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.deleteBook(id);
            redirectAttributes.addFlashAttribute("success", "Book deleted successfully!");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Cannot delete this book because it has borrow history.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "An error occurred while deleting the book.");
        }
        return "redirect:/dashboard";
    }

    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        book.setId(id);
        service.saveBook(book);
        redirectAttributes.addFlashAttribute("success", "Book updated successfully!");
        return "redirect:/dashboard";
    }

    // --- Member Actions ---

    @PostMapping("/members/add")
    public String addMember(@ModelAttribute Member member) {
        service.saveMember(member);
        return "redirect:/dashboard";
    }

    @PostMapping("/members/update/{id}")
    public String updateMember(@PathVariable Long id, @ModelAttribute Member member, RedirectAttributes redirectAttributes) {
        member.setId(id);
        service.saveMember(member);
        redirectAttributes.addFlashAttribute("success", "Member updated successfully!");
        return "redirect:/dashboard";
    }

    @GetMapping("/members/delete/{id}")
    public String deleteMember(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.deleteMember(id);
            redirectAttributes.addFlashAttribute("success", "Member deleted successfully!");
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "Cannot delete this member because they have borrow history.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "An error occurred while deleting the member.");
        }
        return "redirect:/dashboard";
    }

    // --- Issue/Return Actions ---

    @PostMapping("/issue")
    public String issueBook(@RequestParam Long bookId, @RequestParam Long memberId, RedirectAttributes redirectAttributes) {
        try {
            service.issueBook(bookId, memberId);
            redirectAttributes.addFlashAttribute("success", "Book issued successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Database Error: Could not issue book. Please check your console.");
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.returnBook(id);
            redirectAttributes.addFlashAttribute("success", "Book returned successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Database Error: Could not return book.");
        }
        return "redirect:/dashboard";
    }

    // --- Export Actions ---

    @GetMapping("/history/export")
    public void exportHistoryToExcel(HttpServletResponse response) throws IOException {
        // Set up the file download headers
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"Transaction_History.csv\"");

        // Fetch the data
        List<BorrowRecord> transactions = service.findAllBorrowRecords();

        // Create a writer to build the file
        PrintWriter writer = response.getWriter();

        // Write the Excel Column Headers
        writer.println("Member Name,Book Title,Start Date & Time,End Date & Time,Status");

        // Formatter to make the dates look nice in Excel
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd yyyy HH:mm");

        // Loop through transactions and write rows
        for (BorrowRecord trans : transactions) {
            String member = trans.getMember() != null ? trans.getMember().getFullName() : "Unknown";
            String book = trans.getBook() != null ? trans.getBook().getTitle() : "Unknown";
            String start = trans.getBorrowDate() != null ? trans.getBorrowDate().format(formatter) : "";
            String end = trans.getReturnDate() != null ? trans.getReturnDate().format(formatter) : "-";
            String status = trans.getStatus();

            // We wrap text in quotes ("%s") so commas in names/titles don't break the columns
            writer.printf("\"%s\",\"%s\",\"%s\",\"%s\",\"%s\"\n", member, book, start, end, status);
        }

        writer.flush();
        writer.close();
    }
}