package com.example.BankingTask.AccountManagement.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {
    private String accountNumber;
    private String accountHolderName;
    private String mobileNumber;
    private double balance;
    private LocalDate createdDate;
    private Boolean accountStatus;
}
