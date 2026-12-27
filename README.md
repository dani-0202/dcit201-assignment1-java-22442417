# DCIT 201 Assignment 1

**Name:** Daniel Gyasi  
**Student ID:** 22442417  
**Repository:** https://github.com/dani-0202/dcit201-assignment1-java-22442417

## q1-encapsulation

Run:
```
cd q1-encapsulation
javac *.java
java WalletTest
```
Output:
```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdrawal with wrong PIN: false
Withdrawal of 500: true
Transfer of 1000 to Ferdinand: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Withdrawal with old PIN: false
Withdrawal with new PIN: true
PIN change with wrong old PIN: false
Transfer to same wallet: false
Transfer to null: false
Caught: Phone number must be 10 digits starting with 0
Alberta Amoah (024****567): GHS 6400.00
Ferdinand Oduro (020****543): GHS 1000.00
```

### Why I did not add setBalance()

I left out setBalance() because anyone could use it to change the balance to
whatever they want. That would skip all my checks, like the PIN and the daily
limit. In my class, the balance only changes when money is deposited, withdrawn
or transferred.

### Why I did not add getPin()

The PIN is supposed to be secret. If I had a getPin() method, other code could
read the PIN and use it to take money from the wallet. The class only needs to
check if the PIN entered is correct, so there is no reason to give it out.

### What could go wrong if balance was public

If balance was public, someone could just write wallet.balance = 1000000 and
get money they never deposited. They could also set it to a negative number.
None of the rules would be checked and it would not count as a transaction.

## q2-inheritance

Run:
```
cd q2-inheritance
javac *.java
java VehicleTest
```
Output:
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```
Compiler error from overriding `getRegistrationNumber()` in `Taxi`:
```
Taxi.java:21: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```
The method is `final` in `Vehicle`, so subclasses may not override it. This guarantees every vehicle reports its real registration number.

## q3-polymorphism

Run:
```
cd q3-polymorphism
javac *.java
java PayrollTest
```
Output:
```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 3500.00
I004 | Kwame Addo | Intern | GHS 1200.00
Total payroll: GHS 12700.00
Default bonus: GHS 450.00
15% bonus: GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Addo is on a fixed amount
```
Compile-time polymorphism is the overloading of `calculateBonus`: the compiler picks a version from the arguments. Run-time polymorphism is the overriding of `calculatePay()` and `getRole()`, called through `Employee` references in `toString()` and `totalPayroll()`. The array type only limits which methods can be called. Java chooses the implementation from the actual object at run time (dynamic dispatch).

## q4-abstraction

Run:
```
cd q4-abstraction
javac *.java
java NotificationTest
```
Output:
```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: Reminder: register your course... (GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to student@st.ug.edu.gh: Your results have been release... (GHS 0.00)
Push to tok_abc12345: Library closes at 10pm today. (GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```
Compiler error from `new Notification("a", "b")`:
```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```
`Notification` is abstract, so it cannot be instantiated: three of its methods have no body. It is an abstract class because all channels share fields, a constructor, getters and `send()`. `Schedulable` is an interface because it is only an ability that some notifications have and others (push) do not.

## AI use statement

I used Claude AI to assist in explaining .gitignore and the four object-oriented principles before and during the assignment. It corrected some errors and guided me through running, committing and pushing the work to github. 