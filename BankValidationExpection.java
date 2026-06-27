package com.wipro.bank.exception;

public class BankValidationExpection extends Exception {

    public String message;

    public BankValidationExpection() {
        message = "Invalid Data";
    }

    @Override
    public String toString() {
        return message;
    }
}