package com.davincicell.transaction.service.impl;

import com.davincicell.transaction.entity.Transaction;
import com.davincicell.transaction.entity.UserData;
import com.davincicell.transaction.enums.TransactionType;
import com.davincicell.transaction.model.TransactionModel;
import com.davincicell.transaction.repo.TransactionRepo;
import com.davincicell.transaction.repo.UserRepo;
import com.davincicell.transaction.response.DashResponse;
import com.davincicell.transaction.service.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class TransactionServiceImpl implements TransactionService {

    Logger logger = LoggerFactory.getLogger(TransactionServiceImpl.class);

    private final ModelMapper mapper;
    private final TransactionRepo repo;
    private final HttpServletRequest request;
    private final JwtService jwt;
    private final UserRepo uRepo;

    TransactionServiceImpl (ModelMapper mapper, TransactionRepo repo, HttpServletRequest request, JwtService jwt, UserRepo uRepo) {
        this.mapper = mapper;
        this.repo = repo;
        this.request = request;
        this.jwt = jwt;
        this.uRepo = uRepo;
    }

    private UserData getUserFromToken() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String user = auth.getName();
        logger.info(user);
        return uRepo.findByEmail(user);
    }

    @Override
    public DashResponse dash() {
        BigDecimal totalIncome = repo.getTotalByUserAndType(getUserFromToken(), TransactionType.INCOME.getType());
        BigDecimal totalExpense = repo.getTotalByUserAndType(getUserFromToken(), TransactionType.EXPENSE.getType());
        return new DashResponse(totalIncome, totalExpense, totalIncome.subtract(totalExpense));
    }

    @Override
    public void addTransaction(TransactionModel model) {
        UserData user = getUserFromToken();
        Transaction transaction = mapper.map(model, Transaction.class);
        transaction.setUser(user);
        user.getTransactions().add(transaction);
        logger.info("Mapping complete - {}", model);
        repo.save(transaction);
    }

    @Override
    public Page<Transaction> getAllTransactions(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repo.findByUser(getUserFromToken(), pageable);
    }

    @Override
    public Map<String, Object> getTransactions(TransactionType type, int page, int size) {
        List<Transaction> transactions = new ArrayList<>();
        BigDecimal total = new BigDecimal("0.0");
        for (Transaction action : getAllTransactions(page, size)) {
            if (type.getType().equals(action.getType())) {
                transactions.add(action);
                total = total.add(action.getAmount());
            }
        }
        return Map.of("Total " + type.getType() + ":", total, "List of Transactions:", transactions);
    }

    @Override
    public void updateTransaction(long id, TransactionModel model) {
        UserData user = getUserFromToken();
        Transaction transaction = mapper.map(model, Transaction.class);
        transaction.setUser(user);
        user.getTransactions().add(transaction);
        transaction.setId(id);
        repo.save(transaction);
    }

    @Override
    public void deleteTransaction(long id) {
        repo.deleteById(id);
    }

}
