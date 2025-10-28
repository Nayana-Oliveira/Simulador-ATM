package com.example.atm;

import com.example.atm.model.Account;
import com.example.atm.model.CheckingAccount;
import com.example.atm.model.SavingsAccount;
import com.example.atm.service.ATM;

public class Main {

    public static void main(String[] args) {
        
        Account myAccount = new CheckingAccount("12345-6", 1500.75);
        
        // Account myAccount = new SavingsAccount("98765-4", 5000.00);

        ATM atm = new ATM(myAccount);
        atm.start();
    }
}