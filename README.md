# DCIT 201 – Programming I Assignment

## Student Information
- **Full Name:** Nyansah Richard
- **Student ID:** 22469118
- **Course:** DCIT 201 – Programming I

## GitHub Repository
https://github.com/nyansahrichard09/dcit201-assignment1-java-22469118

---

# Question 1: Encapsulation – Mobile Money Wallet

### How to Run
Open the `q1-encapsulation` folder in the terminal and run:

```powershell
javac *.java
java WalletTest
```

### Program Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Too-large withdrawal: false
Daily limit breach: false
PIN change: true
Invalid phone caught: Invalid phone number.

Final wallet details:
Ama Mensah (024****567): GHS 1500.00
Kofi Mensah (055****321): GHS 1000.00
```

### In Your README

**Why does the class have no setBalance() and no getPin()?**

The class has no `setBalance()` because the balance should only change through methods that validate transactions. It has no `getPin()` because the PIN is confidential and should not be exposed to other classes.

**What could go wrong if balance were public?**

If balance were public, other classes could change it directly without following the wallet rules. This could allow unauthorized changes, incorrect balances and fraudulent transactions.

---

# Question 2: Inheritance – Transport Fares

### How to Run
Open the `q2-inheritance` folder in the terminal and run:

```powershell
javac *.java
java VehicleTest
```

### Program Output

```text
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 40.00
--------------------------------
Reg: GR-5678-24 | Capacity: 18 | Route: Madina to Accra
Fare for 20 km: GHS 21.00
--------------------------------
Reg: GR-9012-24 | Capacity: 4 | Air Conditioned: true
Fare for 20 km: GHS 45.60
--------------------------------
Reg: GR-3456-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 50.00
--------------------------------
Reg: GR-7890-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 90.00
--------------------------------
```

### In Your README

**Class Hierarchy**

```text
              Vehicle
             /   |    \
        Trotro  Taxi  IntercityBus
                         |
                        VipBus
```

**What happens when you try to override getRegistrationNumber() in Taxi?**

The compiler produces an error similar to:

```text
getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final
```

**Explanation:**

The method `getRegistrationNumber()` is declared `final` in the Vehicle class. A final method cannot be overridden by a subclass. This protects the original implementation from being changed.

---

# Question 3: Polymorphism – Staff Payroll

### How to Run
Open the `q3-polymorphism` folder in the terminal and run:

```powershell
javac *.java
java PayrollTest
```

### Program Output

```text
EMPLOYEE PAYROLL
==============================
Staff ID: EMP001 | Name: Richard Nyansah | Role: Salaried | Pay: GHS 3000.00
Staff ID: EMP002 | Name: Comfort Sarpong | Role: Hourly | Pay: GHS 3500.00
Staff ID: EMP003 | Name: Victor Amoah | Role: Commission | Pay: GHS 2500.00
Staff ID: EMP004 | Name: Richmond Mensah | Role: Intern | Pay: GHS 1200.00
==============================
Total Payroll: GHS 10200.00

BONUS CALCULATIONS
10% Bonus: GHS 300.00
15% Bonus: GHS 450.00

EMPLOYEE DESCRIPTIONS
Richard Nyansah is a salaried employee.
Comfort Sarpong worked 170.0 hours.
Victor Amoah made sales of GHS 10000.00.
Richmond Mensah receives a fixed stipend of GHS 1200.00.
```

### In Your README

**Which parts of your code show compile-time polymorphism and run-time polymorphism?**

Compile-time polymorphism is demonstrated through method overloading in the `calculateBonus()` methods, where the methods have different parameter lists.

Run-time polymorphism is demonstrated through method overriding in the employee subclasses, where each subclass provides its own implementation of methods such as `calculatePay()` and `getRole()`.

**Why does each employee print the correct role even though the array type is Employee[]?**

Each object uses its own overridden `getRole()` method at runtime. Java determines the actual object type and calls the appropriate method implementation, even though all the objects are stored in an `Employee[]` array.

---

# Question 4: Abstraction – Student Notification Service

### How to Run
Open the `q4-abstraction` folder in the terminal and run:

```powershell
javac *.java
java NotificationTest
```

### Program Output

```text
NOTIFICATION RESULTS
==============================
Channel: SMS | Recipient: 0241234567 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10
Channel: Email | Recipient: richard@gmail.com | Message: Your registration was successf... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_123456789 | Message: You have a new notification. | Cost: GHS 0.00
Failed: Invalid recipient for Email
Failed: Invalid recipient for SMS
==============================
Total Notification Cost: GHS 0.10

SCHEDULED NOTIFICATIONS
==============================
SMS to 0241234567 scheduled for 2026-12-23 10:00 AM
Email to richard@gmail.com scheduled for 2026-12-23 10:00 AM
```

### In Your README

**What happens when you try new Notification(...) in main?**

The compiler produces an error similar to:

```text
Notification is abstract; cannot be instantiated
```

**Explanation:**

An abstract class cannot be instantiated directly because it may contain abstract methods that have no implementation. A subclass must extend it and provide the required implementations.

**Why is Notification an abstract class while Schedulable is an interface?**

`Notification` is an abstract class because SMS, email and push notifications share common fields and methods, such as recipient, message and send().

`Schedulable` is an interface because it defines a common scheduling behaviour that different notification classes can implement. It allows classes to provide scheduling functionality without requiring them to share the same parent class.

---

# AI Tool Usage Statement

I used ChatGPT as an AI tool to help explain Java programming concepts, understand the assignment requirements, identify and correct programming errors, and improve my understanding of encapsulation, inheritance, polymorphism and abstraction. I reviewed and tested the code while working on the assignment.