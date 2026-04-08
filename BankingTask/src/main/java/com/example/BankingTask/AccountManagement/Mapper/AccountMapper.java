package com.example.BankingTask.AccountManagement.Mapper;

import com.example.BankingTask.AccountManagement.DTO.AccountRequest;
import com.example.BankingTask.AccountManagement.DTO.AccountResponse;
import com.example.BankingTask.AccountManagement.Entity.Account;
import lombok.experimental.UtilityClass;

import java.time.LocalDate;

@UtilityClass
public class AccountMapper {
    public Account toEntity(AccountRequest dto) {
        Account acc = new Account();
        acc.setAccountHolderName(dto.getAccountHolderName());
        acc.setMobileNumber(dto.getMobileNumber());
        acc.setBalance(dto.getBalance());
        acc.setAccountStatus(dto.getAccountStatus());
        acc.setCreatedDate(LocalDate.now());
        return acc;
    }

    public AccountResponse toResponse(Account acc) {
        AccountResponse dto = new AccountResponse();
        dto.setAccountNumber(acc.getAccountNumber());
        dto.setAccountHolderName(acc.getAccountHolderName());
        dto.setMobileNumber(acc.getMobileNumber());
        dto.setBalance(acc.getBalance());
        dto.setAccountStatus(acc.getAccountStatus());
        dto.setCreatedDate(acc.getCreatedDate());
        return dto;
    }
    public String generateId() {
        int random = (int)(Math.random() * 9000000) + 1000000;
        return "IOB" + random;
    }

}
