package com.davincicell.transaction.enums;

public enum TransactionType {
    INCOME("income"),
    EXPENSE("expense");

    private final String type;

    TransactionType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}
