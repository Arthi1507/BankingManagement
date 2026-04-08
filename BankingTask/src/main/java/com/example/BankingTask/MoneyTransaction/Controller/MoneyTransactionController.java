package com.example.BankingTask.MoneyTransaction.Controller;

import com.example.BankingTask.MoneyTransaction.Service.MoneyTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MoneyTransactionController {
    @Autowired
     MoneyTransactionService service;
    @PostMapping("/{id}/deposit")
    public double deposit(@PathVariable String id,
                          @RequestParam double amount) {
        return service.deposit(id, amount);
    }
    @PostMapping("/{id}/withdraw")
    public double withdraw(@PathVariable String id,
                           @RequestParam double amount) {
        return service.withdraw(id, amount);
    }
    @PostMapping("/transfer")
    public String AccountTransfer(@RequestParam String fromId,
                                  @RequestParam String toId,
                                  @RequestParam double amount) {
        return service.transfer(fromId, toId, amount);
    }
}
