package com.example.BankingTask.TransactionManagement.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponseDTO {
    private Long id;
    private Double amount;
    private String type;
    private LocalDateTime createdDate;
    private String message;
    private String accountId;
}
