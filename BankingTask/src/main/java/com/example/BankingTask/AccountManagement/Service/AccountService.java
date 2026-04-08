package com.example.BankingTask.AccountManagement.Service;

import com.example.BankingTask.AccountManagement.DTO.AccountRequest;
import com.example.BankingTask.AccountManagement.DTO.AccountResponse;
import com.example.BankingTask.AccountManagement.Entity.Account;
import com.example.BankingTask.AccountManagement.Exception.InsufficientBalanceException;
import com.example.BankingTask.AccountManagement.Exception.ResourceNotFoundException;
import com.example.BankingTask.AccountManagement.Mapper.AccountMapper;
import com.example.BankingTask.AccountManagement.Repository.AccountRepository;
import com.example.BankingTask.AccountManagement.ServiceInterface.AccountServiceInterface;
import com.example.BankingTask.TransactionManagement.DTO.TransactionResponseDTO;
import com.example.BankingTask.TransactionManagement.Entity.TransactionHistory;
import com.example.BankingTask.TransactionManagement.Mapper.TransactionMapper;
import com.example.BankingTask.TransactionManagement.Repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AccountService implements AccountServiceInterface {
    @Autowired
      AccountRepository repository;

    @Override
    public AccountResponse createAccount(AccountRequest dto) {

            Account acc = AccountMapper.toEntity(dto);
        acc.setAccountNumber(AccountMapper.generateId());
                 repository.save(acc);
                 return   AccountMapper.toResponse(acc);

        }

    @Override
    public  AccountResponse getAccount(String id) {
     Account account=    repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
       return  AccountMapper.toResponse(account);

    }

    @Override
    public AccountResponse updateAccount(String id, AccountRequest dto) {

        Account account=    repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
          account.setAccountHolderName(dto.getAccountHolderName());
          account.setMobileNumber(dto.getMobileNumber());
          account.setAccountStatus(dto.getAccountStatus());
          account.setBalance(dto.getBalance());
        account= repository.save(account);
            return AccountMapper.toResponse(account);
        }

    @Override
    public void deleteAccount(String id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));

        repository.delete(account);
    }


}

