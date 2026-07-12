package com.example.Bank.Exception;

public class BankUserNotFoundException extends RuntimeException {
    public BankUserNotFoundException(String message) {
        super(message);
    }
}
