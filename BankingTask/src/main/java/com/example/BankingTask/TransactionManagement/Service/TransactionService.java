package com.example.BankingTask.TransactionManagement.Service;

import com.example.BankingTask.AccountManagement.Exception.ResourceNotFoundException;
import com.example.BankingTask.TransactionManagement.DTO.TransactionResponseDTO;
import com.example.BankingTask.TransactionManagement.Mapper.TransactionMapper;
import com.example.BankingTask.TransactionManagement.Repository.TransactionRepository;
import com.example.BankingTask.TransactionManagement.ServiceInterface.TransactionServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService implements TransactionServiceInterface {
    @Autowired
    private TransactionRepository repository;
    @Override
    public List<TransactionResponseDTO> getAllTransactions(String accId) {

        List<TransactionResponseDTO> list = repository
                .findByAccountAccountNumber(accId)
                .stream()
                .map(TransactionMapper::toDTO)
                .toList();

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No transactions found for account: " + accId);
        }

        return list;
    }

    @Override
    public List<TransactionResponseDTO> getTransactionsByType(String accId, String type) {

        List<TransactionResponseDTO> list = repository
                .findByAccountAccountNumberAndType(accId, type.toUpperCase())
                .stream()
                .map(TransactionMapper::toDTO)
                .toList();

        if (list.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No " + type + " transactions found for account: " + accId
            );
        }

        return list;
    }
}
