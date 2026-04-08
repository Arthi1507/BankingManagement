package com.example.BankingTask.AccountManagement.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequest {
    @NotNull(message = "Username must not be null")
    @NotBlank(message = "name must not be blank or empty")

    private String accountHolderName;
    @NotBlank(message = "Mobile number must not be blank")
    @Size(min=10,max =10, message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @NotNull(message = "Balance must not be null")
    @PositiveOrZero(message = "Balance must be zero or positive")
    @Min(value = 500 ,message = "Minimum Balance 500")
    private Double balance;
    @AssertTrue(message = "Account must be active (true only allowed)")
    private Boolean accountStatus;
}
