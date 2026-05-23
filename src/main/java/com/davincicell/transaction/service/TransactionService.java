package com.davincicell.transaction.service;

import com.davincicell.transaction.entity.Transaction;
import com.davincicell.transaction.enums.TransactionType;
import com.davincicell.transaction.model.TransactionModel;
import com.davincicell.transaction.response.DashResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;

public interface TransactionService {
    public DashResponse dash();
    public void addTransaction(TransactionModel transaction);
    public Page<Transaction> getAllTransactions(int page, int size);
    public Map<String, Object> getTransactions(TransactionType type, int page, int size);
    public void updateTransaction(long id, TransactionModel model);
    public void deleteTransaction(long id);
}
