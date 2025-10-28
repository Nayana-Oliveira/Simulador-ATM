package com.example.atm.service;

import com.example.atm.exception.InsufficientFundsException;
import com.example.atm.model.Account;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ATM {

    private Account currentAccount;
    private Scanner scanner;

    public ATM(Account account) {
        this.currentAccount = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice = -1;
        while (choice != 0) {
            showMenu();
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); 

                switch (choice) {
                    case 1:
                        performWithdraw();
                        break;
                    case 2:
                        performDeposit();
                        break;
                    case 3:
                        showStatement();
                        break;
                    case 0:
                        System.out.println("Obrigado por usar o ATM. Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, insira um número.");
                scanner.nextLine(); 
                choice = -1; 
            }
        }
        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n--- Simulador de Caixa Eletrônico ---");
        System.out.println("Bem-vindo(a)! Conta: " + currentAccount.getAccountNumber());
        System.out.println("Saldo: " + currentAccount.getFormattedBalance());
        System.out.println("\nEscolha uma opção:");
        System.out.println("1. Sacar");
        System.out.println("2. Depositar");
        System.out.println("3. Ver Extrato");
        System.out.println("0. Sair");
        System.out.print("Opção: ");
    }

    private void performWithdraw() {
        try {
            System.out.print("Digite o valor para sacar: ");
            double amount = scanner.nextDouble();
            scanner.nextLine(); 
            currentAccount.withdraw(amount);
        } catch (InsufficientFundsException e) {
            System.out.println("Erro ao sacar: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: Valor inválido. Use vírgula para decimais.");
            scanner.nextLine();
        }
    }

    private void performDeposit() {
        try {
            System.out.print("Digite o valor para depositar: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();
            currentAccount.deposit(amount);
        } catch (InputMismatchException e) {
            System.out.println("Erro: Valor inválido. Use vírgula para decimais.");
            scanner.nextLine();
        }
    }

    private void showStatement() {
        System.out.println(currentAccount.getStatement());
    }
}