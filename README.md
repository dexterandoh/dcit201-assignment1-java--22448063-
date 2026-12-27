# DCIT 201 Assignment 1: Object-Oriented Programming in Java

## Student Information

- **Full name:** Dexter Kojo Andoh
- **Student ID:** [22448063]
- **Public repository:** https://github.com/dexterandoh/dcit201-assignment1-java--22448063-

## Requirements and Running the Programs

Use a JDK (Java 16+ for pattern matching with `instanceof`). Open the repository root in VS Code. Run the following commands in its PowerShell terminal. Compile successfully before capturing outputs.

### Q1: Encapsulation (Mobile Money Wallet)

```powershell
cd .\q1-encapsulation
javac MoMoWallet.java WalletTest.java
java WalletTest
cd ..
```

**Actual Q1 output** (paste the full output from your own `java WalletTest` run):

```text
[TEST 1: Deposit
true
TEST 2: Withdrawal
true
TEST 3: Wrong PIN
false
TEST 4: Insufficient Balance
false
TEST 5: Invalid Deposit
false
TEST 6: Invalid Withdrawal
false
```]
```

**In your README: Why is there no `setBalance()` and no `getPin()`? What could go wrong if balance were public?**

There is no `setBalance()` because balance changes must happen only through controlled operations such as `deposit()`, `withdraw()` and `transfer()`. These methods check transaction rules, including positive amounts, sufficient funds, PIN verification and the daily withdrawal limit. A public setter could bypass those checks. There is no `getPin()` because exposing the PIN would let other code retrieve a secret used to authorize withdrawals. If `balance` were public, other code could change it directly, including setting it to a negative value or increasing it without a deposit. That would make the wallet's transaction records and security checks unreliable.

### Q2: Inheritance (Transport Fares)

```powershell
cd .\q2-inheritance
javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java
java VehicleTest
cd ..
```

**Actual Q2 output** (paste the full output from your own `java VehicleTest` run):

```text
[```text
================================
      VEHICLE FARE TEST
================================

Vehicle Type: Vehicle
Reg: GR-1234-24 | Capacity: 15
Fare for 10.0 km: GHS 20.00
--------------------------------

Vehicle Type: Trotro
Reg: GT-2345-24 | Capacity: 18 | Route: Circle to Madina
Fare for 10.0 km: GHS 11.00
--------------------------------

Vehicle Type: Taxi
Reg: GW-3456-24 | Capacity: 4 | A/C: true
Fare for 10.0 km: GHS 120.00
--------------------------------

Vehicle Type: IntercityBus
Reg: AS-4567-24 | Capacity: 45 | Company: STC
Fare for 10.0 km: GHS 200.00
--------------------------------

Vehicle Type: VipBus
Reg: GE-5678-24 | Capacity: 40 | Company: VIP Transport | Wi-Fi: true
Fare for 10.0 km: GHS 450.00
--------------------------------

All vehicle tests completed.
```]

**In your README: Class hierarchy**

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

**In your README: What happens when `Taxi` tries to override `getRegistrationNumber()`?**

`Vehicle.getRegistrationNumber()` is declared `final`, so a subclass cannot override it. For example, a temporary test declaration inside `Taxi` such as:

```java
@Override
public String getRegistrationNumber() {
    return "TEST";
}
```

produces a compiler error because the inherited method is final. The following error was reproduced with a minimal Java example (not copied from my actual project run):

```text
Taxi.java:1: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
1 error
```

**For the lecturer's requested compiler evidence:** Temporarily try the override in your own `Taxi.java`, capture the actual `javac` error, then **remove the override** so the submitted code compiles. Paste your terminal's full error here if your lecturer requires your exact output.

### Q3: Polymorphism (Staff Payroll)

```powershell
cd .\q3-polymorphism
javac Employee.java HourlyEmployee.java CommissionEmployee.java Intern.java Payroll.java PayrollTest.java
java PayrollTest
cd ..
```

**Actual Q3 output** (paste the full output from your own `java PayrollTest` run):

```text
[=== Employees ===
Alice Smith (ID: 101) - Hourly Pay: $5600.00
Bob Jones (ID: 102) - Hourly Pay: $4700.00
Carol White (ID: 103) - Commission Pay: $4500.00
Dan Brown (ID: 104) - Intern Pay: $500.00

Total payroll: $15300.00

Bonus for Bob Jones
Default (10%): $470.00
Custom (15%): $705.00

=== Descriptions ===
Alice Smith is paid by the hour.
Bob Jones is paid by the hour.
Carol White earns a base salary plus commission.
Dan Brown is an intern.]
```

**In your README: Which parts show compile-time and run-time polymorphism?**

- **Compile-time polymorphism:** `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` are overloaded methods. Java selects the matching method based on the arguments in the call.
- **Run-time polymorphism:** The `Employee[]` array stores objects of different subclasses. Calling `calculatePay()` or `getRole()` on an `Employee` reference runs the overridden implementation belonging to the actual object, such as `HourlyEmployee` or `CommissionEmployee`.

**Why does each employee print the correct role even though the array is `Employee[]`?**

`Employee.toString()` calls `getRole()` and `calculatePay()` rather than reading a fixed role or pay directly. Java uses dynamic method dispatch to select the overridden methods for each object's actual class at run time. Therefore an `HourlyEmployee` prints `Hourly`, a `CommissionEmployee` prints `Commission`, and an `Intern` prints `Intern`, even when each is referenced through `Employee`.

### Q4: Abstraction (Student Notification Service)

```powershell
cd .\q4-abstraction
javac Notification.java Schedulable.java SmsNotification.java EmailNotification.java PushNotification.java NotificationService.java NotificationTest.java
java NotificationTest
cd ..
```

**Actual Q4 output** (paste the full output from your own `java NotificationTest` run):

```text
[Notification Test Running
=== Sending ===
Sent via SMS to 0412345678: "Your appointment is confirmed ..." (cost: $0.05)
FAILED [SMS]: invalid recipient '12345'
Sent via Email to alice@example.com: "Welcome aboard!" (cost: $0.00)
FAILED [Email]: invalid recipient 'not-an-email'
Sent via Push to tok_abcdefghijkl1234: "New message waiting" (cost: $0.00)
FAILED [Push]: invalid recipient 'tok_short'
Total cost of valid notifications: $0.05

=== Scheduling ===
SMS scheduled for 2027-01-05 09:00
Email scheduled for 2027-01-05 09:00
Scheduling complete.]
```

**In your README: What happens if you try `new Notification(...)` in `main()`?**

`Notification` is abstract, so Java does not allow direct instantiation. A temporary test such as:

```java
Notification n = new Notification("0241234567", "Hello");
```

causes a compile-time error. This error was reproduced with a minimal Java example (not copied from my actual project run):

```text
NotificationAttempt.java:1: error: Notification is abstract; cannot be instantiated
1 error
```

**For the lecturer's requested compiler evidence:** Temporarily try the statement in your own `NotificationTest.java`, capture the actual compiler output, then **remove the statement** so your final code compiles. Paste your terminal's full error here if required.

**Why is `Notification` an abstract class while `Schedulable` is an interface?**

`Notification` is an abstract class because all notifications share stored data (`recipient` and `message`), a constructor, getters and the concrete final `send()` behavior, while subclasses must supply channel-specific validation and costs. `Schedulable` is an interface because scheduling is an optional capability: SMS and email notifications implement it, but push notifications do not. This keeps scheduling separate from the shared notification implementation.

## Final Submission Checklist

- [ ] Confirm and enter student ID.
- [ ] Confirm the GitHub repository is public.
- [ ] Ensure the README is at the top level of the repository.
- [ ] Paste **actual successful run outputs** for Q1–Q4.
- [ ] Paste the **actual compiler errors** from the two required experiments (Q2 and Q4), if your lecturer expects verbatim terminal evidence.
- [ ] Remove the temporary invalid override and abstract-class instantiation attempts.
- [ ] Confirm Q1 includes transfer, changePin, masked phone, transaction counting and toString tests.
- [ ] Confirm Q2 tests all vehicle types for **20 km**.
- [ ] Confirm Q3 tests both bonus overloads and describes every employee.
- [ ] Confirm Q4 tests an SMS **longer than 160 characters** and an invalid recipient.
- [ ] Compile and run all four questions before submitting.
