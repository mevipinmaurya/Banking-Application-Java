package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        boolean running = true;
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
            System.out.println("Choice : " + choice);

            switch (choice){
                case "0" -> running = false;
            }
        }
    }
}
