package com.example.Bank.service;

import com.example.Bank.repository.BankRepsoitory;
import com.example.Bank.Exception.BankUserNotFoundException;
import com.example.Bank.model.Bank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankService {
    @Autowired
    private BankRepsoitory bankRepsoitory;

    public Bank createBank(Bank bank) {
        return bankRepsoitory.save(bank);
    }

    public List<Bank> getAllBankAccount() {
        return bankRepsoitory.findAll();
    }

    public Bank updateAccountById(Long id, Bank bank) {
        Bank existing=bankRepsoitory.findById(id).orElseThrow(()->new BankUserNotFoundException("BankUser Not Found"));
        existing.setName(bank.getName());
        existing.setEmail(bank.getEmail());
        existing.setBalance(bank.getBalance());
        return bankRepsoitory.save(existing);
    }

    public Bank getByAccountId(Long id) {
        return bankRepsoitory.findById(id).orElseThrow(()->new BankUserNotFoundException("User not found"));


    }

    public void deleteById(Long id) {
        bankRepsoitory.findById(id).orElseThrow(()->new BankUserNotFoundException("User not found"));
        bankRepsoitory.deleteById(id);
    }
}
