package com.expensetracker.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name="expenses")
@Data
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private String description;
    private LocalDate date;

    // many expense => one user
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    //Many Expense => one category
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
