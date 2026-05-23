package com.davincicell.transaction.response;

import java.math.BigDecimal;

public record DashResponse(BigDecimal totalIncome, BigDecimal totalExpense, BigDecimal balance) {
}
