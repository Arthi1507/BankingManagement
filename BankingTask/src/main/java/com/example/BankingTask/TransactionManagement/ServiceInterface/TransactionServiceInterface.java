package com.example.BankingTask.TransactionManagement.ServiceInterface;

import com.example.BankingTask.TransactionManagement.DTO.TransactionResponseDTO;

import java.util.List;

public interface TransactionServiceInterface {


        List<TransactionResponseDTO> getAllTransactions(String accId);

        List<TransactionResponseDTO> getTransactionsByType(String accId, String type);

}
