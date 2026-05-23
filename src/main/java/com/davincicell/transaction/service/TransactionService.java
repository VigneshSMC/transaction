package com.davincicell.transaction.service;

import com.davincicell.transaction.entity.Transaction;
import com.davincicell.transaction.enums.TransactionType;
import com.davincicell.transaction.model.TransactionModel;
import com.davincicell.transaction.response.DashResponse;

import java.util.List;
import java.util.Map;

public interface TransactionService {
    public DashResponse dash();
    public void addTransaction(TransactionModel transaction);
    public List<Transaction> getAllTransactions();
    public Map<String, Object> getTransactions(TransactionType type);
    public void updateTransaction(long id, TransactionModel model);
    public void deleteTransaction(long id);
}
