package com.example.BankingTask.AccountManagement.Repository;

import com.example.BankingTask.AccountManagement.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account,String> {

}
