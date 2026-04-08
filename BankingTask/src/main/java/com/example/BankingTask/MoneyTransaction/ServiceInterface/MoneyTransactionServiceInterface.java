package com.example.BankingTask.MoneyTransaction.ServiceInterface;

public interface MoneyTransactionServiceInterface {
    double deposit(String id, double amount);

    double withdraw(String id, double amount);

    String transfer(String fromId, String toId, double amount);
}
