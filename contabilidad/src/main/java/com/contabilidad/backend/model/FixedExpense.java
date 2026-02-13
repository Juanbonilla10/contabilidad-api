package com.contabilidad.backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "fixed_expenses")
public class FixedExpense {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id",nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "card_id",nullable = false)
    private Card card;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "amount",precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(name = "day_of_month",nullable = false)
    private Integer dayOfMonth;

    @Column(name = "active",nullable = false)
    private Boolean active;
}
