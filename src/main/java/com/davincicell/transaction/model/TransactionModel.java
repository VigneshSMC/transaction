package com.davincicell.transaction.model;

import com.davincicell.transaction.enums.TransactionType;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Data
@ToString
public class TransactionModel {
    private TransactionType type;
    private String amount;
    private String category;
    private LocalDate date;
}
