// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet Ebenezer = new MoMoWallet("Ebenezer Quaye Laryea", "0241234567", "1234");
        MoMoWallet John = new MoMoWallet("John Dadzie", "0594396980", "2468");

        //Valid deposit
        System.out.println("Deposit 1000 to Ebenezer: " + Ebenezer.deposit(1000)); // Expected: true
        //Invalid deposit
        System.out.println("Deposit -500 to Ebenezer: " + Ebenezer .deposit(-500)); // Expected: false
        //A withdrawal with a wrong pin
        System.out.println("Withdraw 500 from Ebenezer with wrong pin: " + Ebenezer.withdraw(500, "1230")); // Expected: false
        //A successful withdrawal
        System.out.println("Withdraw 100 from Ebenezer with correct pin: " + Ebenezer.withdraw(500, "1234")); // Expected: true
        //A transfer between two wallets 
         System.out.println("Transfer 200 from Ebenezer to John with correct pin: " + Ebenezer.transfer(John, 200, "1234")); // Expected: true
        //A withdrawal larger than the balance
        System.out.println("Withdraw 600 from Ebenezer with correct pin: " + Ebenezer.withdraw(600, "1234")); // Expected: false
        //A withdrawal that breaks the daily limit
        System.out.println("Withdraw 5000 from Ebenezer with correct pin: " + Ebenezer.withdraw(5000, "1234")); // Expected: false
        //A pin change
        System.out.println("Change pin for Ebenezer from 1234 to 5678: " + Ebenezer.changePin("1234", "5678")); // Expected: true
        //An invalid phone number being caught
        try {
            MoMoWallet wallet3 = new MoMoWallet("Jane Doe", "123456789", "1357"); // Invalid phone number
        } catch (IllegalArgumentException e) {
            System.out.println("Caught an exception for invalid phone number: " + e.getMessage());
        }
        //Printing both wallets details
        System.out.println(Ebenezer);
        System.out.println(John);
        
    
    
    
    
    
    }
}
    
