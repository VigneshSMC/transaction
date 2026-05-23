package com.davincicell.transaction.repo;

import com.davincicell.transaction.entity.Transaction;
import com.davincicell.transaction.entity.UserData;
import com.davincicell.transaction.enums.TransactionType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction, Long> {
    public Page<Transaction> findByUser(UserData user, Pageable page);

    @Query("select coalesce(sum(t.amount), 0) from Transaction t where t.user = :user and t.type = :type")
    public BigDecimal getTotalByUserAndType(UserData user, String type);
}
