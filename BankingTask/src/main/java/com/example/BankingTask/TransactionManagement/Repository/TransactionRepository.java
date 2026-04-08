package com.example.BankingTask.TransactionManagement.Repository;

import com.example.BankingTask.TransactionManagement.Entity.TransactionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionHistory,String> {

        List<TransactionHistory> findByAccountAccountNumber(String accountNumber);

        List<TransactionHistory> findByAccountAccountNumberAndType(String accountNumber, String type);
    }

