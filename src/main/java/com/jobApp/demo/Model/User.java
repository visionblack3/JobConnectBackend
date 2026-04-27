package com.jobApp.demo.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity // Tells MySQL this is a table
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments ID (1, 2, 3...)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String username;
    private String password;
    private String role = "ROLE_USER";
    private String phoneNumber;
}