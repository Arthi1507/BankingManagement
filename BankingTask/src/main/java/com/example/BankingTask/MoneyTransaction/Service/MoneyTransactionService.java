package com.example.BankingTask.MoneyTransaction.Service;

import com.example.BankingTask.AccountManagement.Entity.Account;
import com.example.BankingTask.AccountManagement.Exception.InsufficientBalanceException;
import com.example.BankingTask.AccountManagement.Exception.ResourceNotFoundException;
import com.example.BankingTask.AccountManagement.Repository.AccountRepository;
import com.example.BankingTask.MoneyTransaction.ServiceInterface.MoneyTransactionServiceInterface;
import com.example.BankingTask.TransactionManagement.Entity.TransactionHistory;
import com.example.BankingTask.TransactionManagement.Repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MoneyTransactionService implements MoneyTransactionServiceInterface {
    @Autowired
      AccountRepository repository;
    @Autowired
      TransactionRepository repository1;
    @Override
    @Transactional
    public double deposit(String id, double amount) {
        Account acc = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        // balance update
        acc.setBalance(acc.getBalance() + amount);
        repository.save(acc);

        // transaction save
        TransactionHistory tx = new TransactionHistory();
        tx.setAmount(amount);
        tx.setType("DEPOSIT");
        tx.setCreatedDate(LocalDateTime.now());
        tx.setMessage("Amount Deposited");

        tx.setAccount(acc);

        repository1.save(tx);

        return acc.getBalance();
    }

    @Override
    @Transactional
    public double withdraw(String id, double amount) {
        Account acc =repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        repository.save(acc);
        TransactionHistory tx = new TransactionHistory();
        tx.setAmount(amount);
        tx.setType("WITHDRAW");
        tx.setCreatedDate(LocalDateTime.now());
        tx.setMessage("Amount Withdrawn");

        tx.setAccount(acc);

        repository1.save(tx);
        return acc.getBalance();
    }


    @Transactional
    public String transfer(String fromId, String toId, double amount) {

        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Cannot transfer to same account");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        Account sender = repository.findById(fromId)
                .orElseThrow(() -> new ResourceNotFoundException("Sender not found"));

        Account receiver = repository.findById(toId)
                .orElseThrow(() -> new ResourceNotFoundException("Receiver not found"));

        if (sender.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        // balance update
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        repository.save(sender);
        repository.save(receiver);

        // ✅ Only ONE transaction record
        TransactionHistory tx = new TransactionHistory();
        tx.setAmount(amount);
        tx.setType("TRANSFER");
        tx.setCreatedDate(LocalDateTime.now());
        tx.setMessage("Transfer Success");

        tx.setAccount(sender);          // sender account
        tx.setReferenceAccount(toId);   // receiver account

        repository1.save(tx);

        return "Transfer Success";
    }
    }

