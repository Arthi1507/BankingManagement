package com.example.BankingTask.TransactionManagement.Mapper;

import com.example.BankingTask.TransactionManagement.DTO.TransactionResponseDTO;
import com.example.BankingTask.TransactionManagement.Entity.TransactionHistory;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TransactionMapper {
    public TransactionResponseDTO toDTO(TransactionHistory tx) {

        TransactionResponseDTO dto = new TransactionResponseDTO();

        dto.setId(tx.getId());
        dto.setAmount(tx.getAmount());
        dto.setType(tx.getType());
        dto.setCreatedDate(tx.getCreatedDate());
        dto.setMessage(tx.getMessage());

        dto.setAccountId(tx.getAccount().getAccountNumber());

        return dto;
    }
}
