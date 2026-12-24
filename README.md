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


Question 3: Polymorphism – Staff Payroll

Description: A staff payroll system demonstrating polymorphism.

How to run:

cd Q3-POLYMORPHISM
javac *.java
java PayrollTest

PROGRAM OUTPUT:

=== Each employee ===
ID: S001 | Name: Akosua Mensah | Role: Salaried | Pay: GHS 4000.00
ID: H001 | Name: Kwame Asante | Role: Hourly | Pay: GHS 4375.00
ID: C001 | Name: Esi Owusu | Role: Commission | Pay: GHS 1900.00
ID: I001 | Name: Yaw Darko | Role: Intern | Pay: GHS 1200.00

=== Total payroll ===
Total payroll: GHS 11475.00

=== Bonus for Kwame Asante ===
10% bonus: GHS 437.50
15% bonus: GHS 656.25

=== Descriptions ===
Akosua Mensah is on a fixed amount.
Kwame Asante worked 170 hours.
Esi Owusu sold GHS 8000.00.
Yaw Darko is on a fixed amount.

COMPILE-TIME AND RUN-TIME POLYMORPHISM.
Compile-time polymorphism: The two calculateBonus methods have the same name and different parameter lists. Java chooses which one to call when the code is compiled. The one-argument version simply calls the two-argument version with 10.
Runtime polymorphism: calculatePay(), getRole() and toString() are chosen while the program runs, based on the real object in the array. Even though the array is Employee[], a HourlyEmployee object still runs its own calculatePay().

WHY EACH EMPLOYEE PRINTS THE CORRECT ROLE.
Each employee prints the correct role even though the array type is Employee[] because Employee.toString() calls getRole() and calculatePay() rather than reading the fields. The method that runs is therefore the subclass version and not what is stored in the parent Employee class.

Question 4:
Abstraction – Student Notification Service

DESCRIPTION: A notification system demonstrating abstraction.

HOW TO RUN:

cd Q4-ABSTRACTION
javac *.java
java NotificationTest

PROGRAM OUTPUT:
Long SMS length: 257

=== Sending ===
SMS | 0241234567 | Your exam timetable is now ava... | Cost: GHS 0.05
Email | student@ug.edu.gh | Reminder: registration closes ... | Cost: GHS 0.00
Push Notification | tok_abc123xyz456 | Library hours change next week... | Cost: GHS 0.00
FAILED | SMS | invalid recipient 0241234
SMS | 0501112222 | Dear UG students, the Sakai Or... | Cost: GHS 0.10
Total cost: GHS 0.15

=== Scheduling ===
SMS to 0241234567 scheduled for 2027-01-04 09:00
Email to student@ug.edu.gh scheduled for 2027-01-04 09:00
SMS to 0501112222 scheduled for 2027-01-04 09:00

COMPILATION ERROR:
Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
        Cannot instantiate the type Notification

        at NotificationTest.main(NotificationTest.java:25)

EXPLANATION OF COMPILATION ERROR:
This happened because Notification.java is an abstract class and cannot be instantiated.


Why Notification is an abstract class and Schedulable is an interface:
Notification is an abstract class because it can't be created directly and it also hold what all the notifications share and leave the channel-specific part blank for subclasses to implement or pass values to it.



Schedulable is an Interface because It only describes one ability: schedule(String dateTime).
Only SMS and email implement it, because push can't be scheduled.
A class can implement many interfaces but extend only one class, so the ability sits in an interface rather than in Notification. Also an interface describes a behaviour or a capabilty that can be added to any class that needs it and can use it.



AI Tool Declaration

I used ChatGPT and Claude as a learning assistant to explain programming concepts, clarify assignment requirements and help me understand and troubleshoot errors. The Java code was written by me.