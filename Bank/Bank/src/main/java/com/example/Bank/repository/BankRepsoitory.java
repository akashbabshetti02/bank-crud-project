package com.example.Bank.repository;

import com.example.Bank.model.Bank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankRepsoitory extends JpaRepository<Bank,Long> {
}
