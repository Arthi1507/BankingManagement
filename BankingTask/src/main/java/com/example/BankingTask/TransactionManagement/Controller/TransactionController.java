package com.example.BankingTask.TransactionManagement.Controller;

import com.example.BankingTask.TransactionManagement.DTO.TransactionResponseDTO;
import com.example.BankingTask.TransactionManagement.Service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController

public class TransactionController {

    @Autowired
    private TransactionService service;


    @GetMapping("/{id}/transactions")
    public List<TransactionResponseDTO> getAll(@PathVariable String id) {
        return service.getAllTransactions(id);
    }


    @GetMapping("/{id}/transaction/deposit")
    public List<TransactionResponseDTO> getDeposit(@PathVariable String id) {
        return service.getTransactionsByType(id, "DEPOSIT");
    }


    @GetMapping("/{id}/transaction/withdraw")
    public List<TransactionResponseDTO> getWithdraw(@PathVariable String id) {
        return service.getTransactionsByType(id, "WITHDRAW");
    }


    @GetMapping("/{id}/transaction/transfer")
    public List<TransactionResponseDTO> getTransfer(@PathVariable String id) {
        return service.getTransactionsByType(id, "TRANSFER");
    }
}
