package app;

import service.BankService;
import service.impl.BankServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        boolean running = true;
        BankService bankService = new BankServiceImpl();
        System.out.println("Welcome to console Bank");
        while(running) {
            System.out.println("""
                    1) Open Account
                    2) Deposit
                    3) Withdraw
                    4) Transfer
                    5) Account Statement
                    6) List Accounts
                    7) Search Accounts By Customers Name
                    0) Exit
                    """);
            Scanner scanner = new Scanner(System.in);
            System.out.println("CHOOSE : ");
            String choice = scanner.nextLine().trim();
//            System.out.println("Choice : " + choice);

            switch (choice){
                case "1" -> openAccount(scanner, bankService);
                case "2" -> deposit(scanner);
                case "3" -> withdraw(scanner);
                case "4" -> transfer(scanner);
                case "5" -> statements(scanner);
                case "6" -> listAccounts(scanner, bankService);
                case "7" -> searchAccounts(scanner);
                case "0" -> running = false;
            }
        }
    }

    private static void openAccount(Scanner scanner, BankService bankService) {
        System.out.println("Customer Name : ");
        String name = scanner.nextLine().trim();
        System.out.println("Customer Email : ");
        String email = scanner.nextLine().trim();
        System.out.println("Account Type (SAVINGS/CURRENT) : ");
        String type = scanner.nextLine().trim();
        System.out.println("Initial Deposit (Optional, Blank for 0 : ");
        String amountStr = scanner.nextLine().trim();
        Double initial = Double.valueOf(amountStr);
        String accountNumber = bankService.openAccount(name, email, type);
        if(initial > 0){
            bankService.deposit();
        }
        System.out.println("Account Opened : " + accountNumber);
    }

    private static void deposit(Scanner scanner) {
        System.out.println("Account Number : ");
        String accountNumber = scanner.nextLine().trim();
        System.out.println("Amount : ");
        System.out.println("Deposited");
    }

    private static void withdraw(Scanner scanner) {
    }

    private static void transfer(Scanner scanner) {
    }

    private static void statements(Scanner scanner) {
    }

    private static void listAccounts(Scanner scanner, BankService bankService) {
        bankService.listAccounts().forEach(a->{
            System.out.println(a.getAccountNumber() + " | " + a.getAccountType() +" | "+ a.getBalance());
        });
    }

    private static void searchAccounts(Scanner scanner) {
    }
}
