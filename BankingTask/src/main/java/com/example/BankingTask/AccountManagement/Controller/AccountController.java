package com.example.BankingTask.AccountManagement.Controller;

import com.example.BankingTask.AccountManagement.DTO.AccountRequest;
import com.example.BankingTask.AccountManagement.DTO.AccountResponse;
import com.example.BankingTask.AccountManagement.Service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {
    @Autowired
    AccountService service;
    @PostMapping

    public AccountResponse create(@Valid @RequestBody AccountRequest dto) {

        return service.createAccount(dto);
    }
    @GetMapping("/{id}")
     public AccountResponse get(@Valid @PathVariable String id){

        return  service.getAccount(id);
     }
     @PutMapping("/{id}")
    public AccountResponse updateAccount(@PathVariable String id,@RequestBody AccountRequest dto){
   return service.updateAccount(id, dto);
    }
    @DeleteMapping("/{id}")
    public String  deleteAcc(@PathVariable String id){
          service.deleteAccount(id);
           return  "Successfully deleted Account";
    }

}
