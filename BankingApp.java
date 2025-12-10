package SIMPLE_BANKING_APPLICATION;

public class BankingApp{
    public static void main(String[] args) {
        // Create a new bank account object
        BankAccount bank1 = new BankAccount("Tsion", "101");
        
        // Start the banking application menu
        bank1.showMenu();
    }
}