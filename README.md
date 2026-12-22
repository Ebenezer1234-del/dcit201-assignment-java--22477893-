# dcit201-assignment-java--22477893-
DCIT 201 Assignment 1-Java OOP Principles
STUDENT INFORMATION
NAME: EBENEZER QUAYE LARYEA
STUDENT ID: 22477893
COURSE: DCIT 201
ACADAMIC YEAR: 2026/2027

GitHub REPOSITORY
Repository link: git@github.com:Ebenezer1234-del/dcit201-assignment-java--22477893-.git

PROJECT DESCRIPTION
This project demonstates the four major principles of Object-Oriented Programming(OOP)using Java.
The four principles are:
1.Encapsulation
2.Inheritance
3.Polymorphism
4.Abstraction

Question 1:Encapsulation-Mobile Money Wallet
Description: A mobile money wallet system demonstrating encapsulation.

HOW TO RUN:
cd Q1-ENCAPSULATION
javac *.java
java WalletTest


PROGRAM OUTPUT:
Deposit 1000 to Ebenezer: true
Deposit -500 to Ebenezer: false
Withdraw 500 from Ebenezer with wrong pin: false
Withdraw 100 from Ebenezer with correct pin: true
Transfer 200 from Ebenezer to John with correct pin: true
Withdraw 600 from Ebenezer with correct pin: false
Withdraw 5000 from Ebenezer with correct pin: false
Change pin for Ebenezer from 1234 to 5678: true
Caught an exception for invalid phone number: Invalid phone number. It must be a 10-digit number.
Ebenezer Quaye Laryea (024****567): GHS 300.00
John Dadzie (059****980): GHS 200.00


EXPLANATION:
The class had no setBalance() and getPin() because  setBalance() could have been used to modify the Balance outside the class so any user can change his balance to a higher value. Also getPin() could have been used to retreive the PIN outside the class. this means any user can retreive the password which breaks integrity rules.If the balance were public,All other classes would have gotten access to the balance.

Question 2: Inheritance – Transport Fares

Description: A transport fare system demonstrating inheritance.

How to run:

cd Q2-INHERITANCE
javac *.java
java VehicleTest

Program Output:
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GT-2001-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GB-3003-25 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 45.00

Reg: GV-4004-25 | Capacity: 40 | Company: STC | Wi-Fi: Yes
Fare for 20 km: GHS 67.50

Class Hierarchy:
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

EXPLANATION: This means that Trotro,Taxi and ItercityBus are childeren of or inherit from the parent class(Vehicle.java) where as the Intercity subclass serves as the parent class for VipBus.



COMPILATION ERROR:
Taxi.java:31: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error


EXPLANATION OF COMPILATION ERROR:
We were not able to override the method because it has been declared as final in the Vehicle class. This means that subclasses like the Taxi class are not allowed to replace or change the method. Unlike the CalculateFare method which is not final each of the subclasses can change how fares are calculated.
