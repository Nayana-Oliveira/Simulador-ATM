package com.example.atm.model;

import com.example.atm.exception.InsufficientFundsException;
import java.text.NumberFormat;
import java.util.Locale;

public abstract class Account {

    protected String accountNumber;
    protected double balance;
    protected Locale localeBR = new Locale("pt", "BR");
    protected NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(localeBR);

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public String getFormattedBalance() {
        return currencyFormatter.format(this.balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public abstract String getAccountType();

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Depósito de " + currencyFormatter.format(amount) + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito deve ser positivo.");
        }
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Valor de saque deve ser positivo.");
            return;
        }

        if (amount > this.balance) {
            throw new InsufficientFundsException("Saldo insuficiente. Saldo disponível: " + getFormattedBalance());
        }

        this.balance -= amount;
        System.out.println("Saque de " + currencyFormatter.format(amount) + " realizado com sucesso.");
    }

    public String getStatement() {
        StringBuilder statement = new StringBuilder();
        statement.append("----------------------------------------\n");
        statement.append(" Extrato da Conta\n");
        statement.append("----------------------------------------\n");
        statement.append(" Tipo: " + getAccountType() + "\n");
        statement.append(" Número: " + getAccountNumber() + "\n");
        statement.append(" Saldo Atual: " + getFormattedBalance() + "\n");
        statement.append("----------------------------------------\n");
        return statement.toString();
    }
}