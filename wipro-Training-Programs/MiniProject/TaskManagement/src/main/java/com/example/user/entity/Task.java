package com.example.user.entity;

import jakarta.persistence.*;


@Entity

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String status; 
    @ManyToOne
    private User assignedTo;
}