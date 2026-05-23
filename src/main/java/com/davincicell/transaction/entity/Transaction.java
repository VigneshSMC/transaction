package com.davincicell.transaction.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@Table(name="transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;
    private String type;
    private BigDecimal amount;
    private String category;
    private LocalDate date;
    @ManyToOne(fetch=FetchType.LAZY)
    @JsonIgnore
    private UserData user;
}
