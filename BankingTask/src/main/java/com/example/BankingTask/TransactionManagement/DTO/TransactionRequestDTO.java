package com.example.BankingTask.TransactionManagement.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequestDTO {
    @NotBlank(message = "AccountId is required")
    private String accountId;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @NotBlank(message = "Transaction type is required")
    @Pattern(
            regexp = "DEPOSIT|WITHDRAW|TRANSFER",
            message = "Type must be DEPOSIT, WITHDRAW or TRANSFER"
    )
    private String transactionType;
}
