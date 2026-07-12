package com.example.Bank.controller;

import com.example.Bank.service.BankService;
import com.example.Bank.model.Bank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private BankService bankService;

    @PostMapping
    public ResponseEntity<Bank> createBankAccount(@RequestBody Bank bank){
        Bank created=bankService.createBank(bank);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Bank>>AllBankAccount() {
        List<Bank> banks = bankService.getAllBankAccount();
        return ResponseEntity.status(HttpStatus.OK).body(banks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bank>getByAccountId(@PathVariable Long id){
        Bank banks=bankService.getByAccountId(id);
        return ResponseEntity.status(HttpStatus.OK).body(banks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bank>updateAccountById(@PathVariable Long id,@RequestBody Bank bank){
        Bank banks=bankService.updateAccountById(id,bank);
        return ResponseEntity.status(HttpStatus.OK).body(banks);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccountUser(@PathVariable Long id){
        bankService.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).body("Bank Account Deleted Successfully");
    }




}
