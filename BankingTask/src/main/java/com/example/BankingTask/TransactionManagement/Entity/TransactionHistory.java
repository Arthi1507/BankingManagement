package com.example.BankingTask.TransactionManagement.Entity;

import com.example.BankingTask.AccountManagement.Entity.Account;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    private String type;
    private LocalDateTime createdDate;
    private String message;
    private String referenceAccount;

    @ManyToOne
    @JoinColumn(name = "account_id") // better name
    private Account account;
}
