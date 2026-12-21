package com.example.library_management.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String isbn;      // Added
    private String category;  // Added
    private Integer quantity;
    private String coverImage; // Store URL or path to image
}