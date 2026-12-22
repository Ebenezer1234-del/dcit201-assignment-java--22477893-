// FULL NAME: EBENEZER QUAYE LARYEA
// STUDENT ID: 22477893
// QUESTION 1 
public class MoMoWallet {
private String ownerName;
private final String phoneNumber;
private String pin;
private double balance;
private double withdrawnToday;
private int transactionCount;
public static final double DAILY_LIMIT = 5000.00;
//the constructor
public MoMoWallet(String ownerName, String phoneNumber, String pin) {
    if (phoneNumber == null || phoneNumber.length() != 10 ||!phoneNumber.matches("0[0-9]{9}")) {
        throw new IllegalArgumentException("Invalid phone number. It must be a 10-digit number.");
    }
    if (pin == null || pin.length() != 4 || !pin.matches("\\d{4}")) {
        throw new IllegalArgumentException("Invalid PIN. It must be a 4-digit number.");
    }
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0;
}
//the deposit method
public boolean deposit(double amount) {
    if (amount <= 0) {
        return false;
    }
    balance += amount;
    transactionCount++;
    return true;
}
// the withdraw method
public boolean withdraw(double amount, String pin) {
    if (!this.pin.equals(pin)) {
        return false; // Incorrect PIN
    }
    if (amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
        return false; // Invalid withdrawal
    }
    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;
    return true;

}
// the transfer method
public boolean transfer(MoMoWallet to, double amount, String pin) {

    if (to == null || to == this) {
        return false;
    }

    if (!this.withdraw(amount, pin)) {
        return false;
    }

    if (!to.deposit(amount)) {
        return false;
    }

    return true;
}
//Change pin method
public boolean changePin(String oldPin, String newPin){
    if(!oldPin.equals(this.pin)){
        return false;
    }
    if(newPin == null || !newPin.matches("\\d{4}")){
        return false;
    }
    this.pin = newPin;
    return true;
}
// Getters for the private fields
public String getOwnerName() {
    return ownerName;
}
public String getMaskedPhone() {
    return phoneNumber; 
}
public double getBalance() {
    return balance;}
public int getTransactionCount() {
    return transactionCount;}
public String getMaskedPhoneNumber() {
    return  phoneNumber.substring(0, 3) + "****"+ phoneNumber.substring(7,10);}

// to string ovverride
@Override
public String toString(){
    return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhoneNumber(), balance);  

}










}