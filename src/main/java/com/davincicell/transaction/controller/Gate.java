package com.davincicell.transaction.controller;

import com.davincicell.transaction.entity.Transaction;
import com.davincicell.transaction.enums.TransactionType;
import com.davincicell.transaction.model.TransactionModel;
import com.davincicell.transaction.response.DashResponse;
import com.davincicell.transaction.service.TransactionService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@SecurityRequirement(name = "bearerAuth")
public class Gate {

    private final TransactionService service;

    Gate(TransactionService service) {
        this.service = service;
    }

    @GetMapping("/")
    public ResponseEntity<DashResponse> dashboard() {
        return new ResponseEntity<>(service.dash(), HttpStatus.OK);
    }

    @PostMapping("/addTransaction")
    public ResponseEntity<TransactionModel> addTransaction(@RequestBody TransactionModel transaction) {
        service.addTransaction(transaction);
        return new ResponseEntity<>(transaction, HttpStatus.CREATED);
    }

    @GetMapping("/allTransactions")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return new ResponseEntity<> (service.getAllTransactions(), HttpStatus.OK);
    }

    @GetMapping("/transactions")
    public ResponseEntity<Map<String, Object>> getExpenses(@RequestParam TransactionType type) {
        return new ResponseEntity<> (service.getTransactions(type), HttpStatus.OK);
    }

    @PutMapping("/updateTransaction/{id}")
    public ResponseEntity<String> updateTransaction(@PathVariable long id, @RequestBody TransactionModel model) {
        service.updateTransaction(id, model);
        return new ResponseEntity<>("", HttpStatus.OK);
    }

    @DeleteMapping("/deleteTransaction/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable long id) {
        service.deleteTransaction(id);
        return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
    }
}
