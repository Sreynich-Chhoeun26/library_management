package com.example.library_management.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    // The gender field we added for the HTML form (M or F)
    private String gender;

    @Column(unique = true)
    private String email;

    private String phone;

    private String type; // STUDENT or STAFF

    private LocalDate joinedDate;

    private String status; // ACTIVE or INACTIVE
}