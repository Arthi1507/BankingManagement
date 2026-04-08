package com.example.BankingTask.AccountManagement.Entity;

import com.example.BankingTask.TransactionManagement.Entity.TransactionHistory;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Account {

    @Id
    private String accountNumber;
    private String accountHolderName;
    private String mobileNumber;
    private double balance;
    private LocalDate createdDate;
    private Boolean accountStatus;
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL)
    private List<TransactionHistory> transactions;
}