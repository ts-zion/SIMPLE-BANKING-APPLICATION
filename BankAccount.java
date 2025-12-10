package SIMPLE_BANKING_APPLICATION;

import java.util.Scanner;

/**
 * BankAccount class handles all banking operations
 * Manages balance, deposits, withdrawals, and transactions
 */
public class BankAccount {
    int balance;
    int previousTransaction;
    String customerName;
    String customerId;
    
    /**
     * Constructor - automatically called when object is created
     * @param cName - Customer name
     * @param cId - Customer ID
     */
    public BankAccount(String cName, String cId) {
        this.customerName = cName;
        this.customerId = cId;
    }
    
    /**
     * Deposit money into the account
     * @param amount - Amount to deposit
     */
    void deposit(int amount) {
        if (amount != 0) {
            balance = balance + amount;
            previousTransaction = amount;
        }
    }
    
    /**
     * Withdraw money from the account
     * @param amount - Amount to withdraw
     */
    void withdraw(int amount) {
        if (amount != 0) {
            balance = balance - amount;
            previousTransaction = -amount;
        }
    }
    
    /**
     * Get previous transaction information
     * Shows whether last action was deposit or withdrawal
     */
    void getPreviousTransaction() {
        if (previousTransaction > 0) {
            System.out.println("Deposited: " + previousTransaction);
        } else if (previousTransaction < 0) {
            System.out.println("Withdrawn: " + Math.abs(previousTransaction));
        } else {
            System.out.println("No transaction occurred");
        }
    }
    
    /**
     * Display menu and handle all user interactions
     * Runs in a loop until user chooses to exit
     */
    void showMenu() {
        char option = '\0';
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Welcome " + customerName);
        System.out.println("Your ID is " + customerId);
        System.out.println();
        
        System.out.println("A. Check Balance");
        System.out.println("B. Deposit");
        System.out.println("C. Withdraw");
        System.out.println("D. Previous Transaction");
        System.out.println("E. Exit");
        
        do {
            System.out.println("=======================");
            System.out.println("Enter an option");
            System.out.println("=======================");
            
            option = Character.toUpperCase(sc.next().charAt(0));
            System.out.println();
            
            switch(option) {
                case 'A':
                    System.out.println("=======================");
                    System.out.println("Balance = " + balance);
                    System.out.println("=======================");
                    System.out.println();
                    break;
                    
                case 'B':
                    System.out.println("=======================");
                    System.out.println("Enter amount to deposit:");
                    System.out.println("=======================");
                    int amount = sc.nextInt();
                    deposit(amount);
                    System.out.println();
                    break;
                    
                case 'C':
                    System.out.println("=======================");
                    System.out.println("Enter amount to withdraw:");
                    System.out.println("=======================");
                    int amount2 = sc.nextInt();
                    withdraw(amount2);
                    System.out.println();
                    break;
                    
                case 'D':
                    System.out.println("=======================");
                    getPreviousTransaction();
                    System.out.println("=======================");
                    System.out.println();
                    break;
                    
                case 'E':
                    System.out.println("=======================");
                    break;
                    
                default:
                    System.out.println("Invalid option! Please try again.");
                    break;
            }
            
        } while (option != 'E');
        
        System.out.println("Thank you for using our services!");
    }
}