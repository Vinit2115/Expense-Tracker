package com.vinit.Expense_Tracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Expense
{
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @NotNull
    private String title;

    @NotNull
    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    private LocalDate date;

    private String description;

    @Override
    public String toString()
    {
        return  "Title: " + title +
                "\nAmount: " + amount +
                "\nCategory: " + category.getName() +
                "\nDate: " + date +
                "\nDescription: " + description;
    }
}