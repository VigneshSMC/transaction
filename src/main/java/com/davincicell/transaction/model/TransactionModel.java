package com.davincicell.transaction.model;

import com.davincicell.transaction.enums.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Data
@ToString
public class TransactionModel {
    @NotNull
    private TransactionType type;
    @NotBlank
    private String amount;
    @NotBlank
    private String category;
    @NotNull
    private LocalDate date;
}
