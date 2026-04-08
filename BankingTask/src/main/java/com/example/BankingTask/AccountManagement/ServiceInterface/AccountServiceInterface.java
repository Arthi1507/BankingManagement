package com.example.BankingTask.AccountManagement.ServiceInterface;

import com.example.BankingTask.AccountManagement.DTO.AccountRequest;
import com.example.BankingTask.AccountManagement.DTO.AccountResponse;
import com.example.BankingTask.TransactionManagement.DTO.TransactionResponseDTO;

import java.util.List;

public interface AccountServiceInterface {
    AccountResponse createAccount(AccountRequest dto);

    AccountResponse  getAccount(String id);

    AccountResponse updateAccount(String id, AccountRequest dto);

    void deleteAccount(String id);




}
