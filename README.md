# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** Kofi Acheampong
**Student ID:** 22475964
**Repository:** https://github.com/c4rtafx/dcit201-assignment1-java-22475964

This assignment has four programs, one for each principle of object-oriented programming: encapsulation (a mobile money wallet), inheritance (transport fares), polymorphism (staff payroll) and abstraction (a student notification service). Each question is in its own folder with its own test program.

I used Java 17 or later, because Question 3 uses pattern matching with `instanceof`. I wrote and ran everything on Java 21. There are no `package` statements, so each folder compiles and runs on its own.

## How to run

Start in the top folder of the repository, then go into the question you want:

| Question | Commands |
|---|---|
| 1. Encapsulation | `cd q1-encapsulation`, then `javac *.java`, then `java WalletTest` |
| 2. Inheritance | `cd q2-inheritance`, then `javac *.java`, then `java VehicleTest` |
| 3. Polymorphism | `cd q3-polymorphism`, then `javac *.java`, then `java PayrollTest` |
| 4. Abstraction | `cd q4-abstraction`, then `javac *.java`, then `java NotificationTest` |

Run `cd ..` before moving to the next question. The `.gitignore` file contains `*.class`, so compiled files are not committed.

---

## Question 1: Encapsulation (Mobile Money Wallet)

All six fields of `MoMoWallet` are private, and the only ways to change them are `deposit`, `withdraw`, `transfer` and `changePin`. Each of those checks its rules first and returns `false` if something is wrong, so the wallet can never end up in an invalid state.

`transfer` calls my own `withdraw()` on the sender and `deposit()` on the receiver instead of repeating the checks. That means a transfer automatically needs the right PIN, enough balance and room under the daily limit, and it adds one transaction to each wallet. The receiver is checked for null and for being the same wallet before any money moves. I did not add a daily reset for `withdrawnToday`, because the question does not ask for one.

### Why there is no `setBalance()` and no `getPin()`

There is no `setBalance()` because it would let any code put any number into the balance without a real deposit. Someone could give themselves GHS 1,000,000, skip the daily limit, and the transaction count would no longer match the balance. The balance should only move through `deposit`, `withdraw` and `transfer`, which check the rules and keep the count right.

There is no `getPin()` because the PIN is the secret that proves the owner is the one asking. If any class could read it, the PIN would protect nothing. The wallet only ever compares a PIN that someone enters with the stored one, using a private method, and never shows it.

If `balance` were public, any other class could write `wallet.balance = -500` or `wallet.balance = 9999999` and no rule would run. Money could appear from nowhere or go negative, withdrawals would stop checking the balance, and a bug in any part of the program could silently corrupt a wallet. I tried it, and the compiler refuses because the field is private:

```text
BadMain.java:4: error: balance has private access in MoMoWallet
        w.balance = 1000000;
         ^
1 error
```

### Output of `java WalletTest`

```text
--- Deposits ---
Valid deposit of 6000: true
Deposit of 0 (should fail): false
Deposit of -50 (should fail): false
Deposit of NaN (should fail): false

--- Withdrawals ---
Wrong PIN (should fail): false
Withdraw 1000 with right PIN: true
Withdraw 99999, more than balance (should fail): false
Withdraw 4500, over daily limit (should fail): false

--- Transfers ---
Transfer 500 to Kojo: true
Transfer with wrong PIN (should fail): false
Transfer to self (should fail): false
Transfer to null (should fail): false

--- PIN change ---
Change PIN 1234 -> 2468: true
Old PIN now rejected: false
New PIN accepted: true
Change to a 2-digit PIN (should fail): false
Change with wrong old PIN (should fail): false

--- Daily limit edge cases ---
Withdraw exactly 5000: true
Then withdraw 1 more (should fail): false
Transfer 200 with only 100 (should fail): false

--- Invalid wallets ---
Invalid phone caught: Phone number must have 10 digits and start with 0.
Invalid PIN caught: PIN must be exactly 4 digits.
Empty name caught: Owner name cannot be empty.

--- Final state ---
Ama Mensah (024****567): GHS 4490.00
Kojo Asare (020****543): GHS 500.00
Transactions: Ama = 4, Kojo = 1
```

---

## Question 2: Inheritance (Transport Fares)

### Class hierarchy

```text
Vehicle
 |-- Trotro
 |-- Taxi
 `-- IntercityBus
      `-- VipBus
```

`Vehicle` holds everything the vehicles have in common (registration number, capacity, base fare, the standard fare formula and `getDetails()`), so it is written once. `Trotro`, `Taxi` and `IntercityBus` extend it and only add or change what is different. `VipBus` extends `IntercityBus`, so it gets the company and the intercity fare, and then multiplies that fare by 1.5.

Every subclass constructor starts with `super(...)`. For `Taxi`, the capacity of 4 is passed to `super` inside the constructor, which is why its constructor has no capacity parameter. `IntercityBus` does not override `calculateFare()`, so it uses the normal formula from `Vehicle`. `VipBus` calls `super.calculateFare(km)` and does not repeat the formula. The subclasses use only the `protected baseFare`, and none of them touch the private fields of `Vehicle`.

### Trying to override `getRegistrationNumber()` in `Taxi`

I temporarily added this method to `Taxi.java`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

and the compiler gave this error:

```text
Taxi.java:26: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, and Java does not allow a `final` method to be overridden. I think this makes sense for a registration number, because it identifies one real vehicle. If a subclass could change what it returns, then two parts of the program might see different registration numbers for the same vehicle. After testing this I removed the method, so the submitted `Taxi.java` compiles.

### Output of `java VehicleTest`

```text
Details and fare for a 20 km trip:
Reg: GR-1234-24 | Capacity: 15 | Fare: GHS 35.00
Reg: GT-2200-25 | Capacity: 18 | Route: Madina to Legon | Fare: GHS 20.00
Reg: GW-9012-24 | Capacity: 4 | A/C: Yes | Fare: GHS 48.00
Reg: AS-3344-25 | Capacity: 45 | Company: STC | Fare: GHS 50.00
Reg: GR-7788-25 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes | Fare: GHS 90.00

PASS: Plain vehicle
PASS: Trotro
PASS: Taxi with A/C
PASS: Intercity bus
PASS: VIP bus
PASS: Taxi without A/C
PASS: Zero km gives the base fare
PASS: Taxi capacity is always 4
PASS: invalid capacity rejected (Capacity must be more than 0.)
```

---

## Question 3: Polymorphism (Staff Payroll)

### Compile-time and run-time polymorphism

**Compile-time polymorphism** is method overloading. In `Payroll` there are two methods called `calculateBonus`: one takes an `Employee`, and the other takes an `Employee` and a `double percent`. The compiler looks at the arguments in the call and decides which one to use before the program runs. `calculateBonus(staff[0])` uses the first and `calculateBonus(staff[0], 15)` uses the second.

**Run-time polymorphism** is method overriding. `HourlyEmployee` and `CommissionEmployee` override `calculatePay()` and `getRole()`, and `Intern` overrides `getRole()`. The calls in `Payroll.totalPayroll()` and in `Employee.toString()` are decided while the program runs, from the real object, not from the variable type.

**Why every employee prints the right role although the array is `Employee[]`:** the array type is only the type of the reference, and each slot points to a real `HourlyEmployee`, `CommissionEmployee` or `Intern` object. When the code calls `getRole()` or `calculatePay()`, Java does not look at the reference type. It looks at the actual class of the object and runs that class's version (dynamic dispatch). This is also why `Employee.toString()` calls `getRole()` and `calculatePay()` and does not read its own fields. The inherited `toString()` therefore prints the hourly pay for an hourly worker and "Intern" for an intern. If it used the private fields, every employee would print "Salaried" and a salary of 0 or the base amount.

`describe()` is the one place that does need the real type, because only `HourlyEmployee` has `getHoursWorked()` and only `CommissionEmployee` has `getSalesTotal()`. Pattern matching with `instanceof` checks the type and gives me a correctly typed variable (`hourly` or `commission`) in one step.

### Output of `java PayrollTest`

```text
Staff:
S001 | Akosua | Salaried | GHS 3500.00
H002 | Yaw | Hourly | GHS 3500.00
C003 | Esi | Commission | GHS 2500.00
I004 | Kweku | Intern | GHS 1200.00

Total payroll: GHS 10700.00
Default bonus (10%) for Akosua: GHS 350.00
15% bonus for Akosua: GHS 525.00

Descriptions:
Akosua is on a fixed amount
Yaw worked 170.0 hours
Esi sold GHS 10000.00
Kweku is on a fixed amount

Checks:
PASS: Hourly, exactly 160 hours (no overtime)
PASS: Hourly, 161 hours (1 overtime hour)
PASS: Hourly, 0 hours
PASS: Commission pay
PASS: Intern stipend
PASS: Total payroll
PASS: Default bonus
PASS: 15 percent bonus
PASS: negative hours rejected
```

---

## Question 4: Abstraction (Student Notification Service)

`NotificationService` only works with the `Notification` type. It never mentions SMS, email or push, so a new channel could be added without changing the service. Each channel supplies three things: its name, its rule for a valid recipient, and its cost. `send()` is `final` in `Notification`, so the steps of sending (check the recipient, cut the message to 30 characters, build the result) are the same for every channel and cannot be changed by a subclass.

A few details worth knowing:

- SMS costs GHS 0.05 for every 160 characters or part of 160. A 160-character message costs 0.05, a 161-character message costs 0.10, and an empty message costs nothing.
- For email I check for an `@` and a `.` after it, as the question says. I also require at least one character before the `@`, so `@ug.edu` is rejected.
- A `null` message is stored as an empty string, so `send()` and the SMS cost never throw a `NullPointerException`.
- `sendAll()` prints the result of every notification, but only adds the cost of the valid ones.
- `scheduleAll()` only schedules notifications that are valid and are also `Schedulable`, so push notifications are skipped.

### Trying `new Notification(...)`

I put this in a temporary `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

and the compiler gave this error:

```text
BadMain.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` has abstract methods (`getChannel()`, `isValidRecipient()` and `getCost()`) with no body. An object of the class itself would have nothing to run when one of them is called, and "a notification with no channel" does not exist in real life, so Java does not allow it. Only the concrete subclasses, which fill in those methods, can be created. I deleted the temporary file afterwards.

### Why `Notification` is an abstract class and `Schedulable` is an interface

`Notification` is an abstract class because SMS, email and push are all kinds of notification, and they share state and behaviour: the recipient, the message, the getters and the `send()` steps. An abstract class lets me write that shared code once and still force every channel to provide its own validation, cost and channel name.

`Schedulable` is an interface because scheduling is an ability that only some notifications have, and it has nothing to do with what a notification is. SMS and email can be scheduled, but push cannot. An interface can be added to any class, whatever its parent is, and a class can implement it without being forced into a hierarchy. Because Java only allows one parent class, an interface is the right way to add an optional ability like this. It is also why `NotificationService` can ask `instanceof Schedulable` and treat only those objects as schedulable.

### Output of `java NotificationTest`

```text
Sending all notifications:
SMS to 0241234567 | Your registration has been app... | Cost: GHS 0.05
SMS to 0209876543 | AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHS 0.10
Email to student@ug.edu.gh | Please check the faculty notic... | Cost: GHS 0.00
Push to tok_abcdefgh123 | You have a new message. | Cost: GHS 0.00
FAILED SMS: invalid recipient 12345
FAILED Email: invalid recipient student@ug
FAILED Push: invalid recipient tok_short
SMS to 0241234567 |  | Cost: GHS 0.00
Total cost: GHS 0.15

Scheduling for 2027-01-10 09:00:
Scheduled SMS to 0241234567 for 2027-01-10 09:00
Scheduled SMS to 0209876543 for 2027-01-10 09:00
Scheduled Email to student@ug.edu.gh for 2027-01-10 09:00
Scheduled SMS to 0241234567 for 2027-01-10 09:00

Checks:
PASS: SMS cost, 0 characters
PASS: SMS cost, 160 characters
PASS: SMS cost, 161 characters
PASS: SMS cost, 320 characters
PASS: SMS cost, 321 characters
PASS: Total cost of valid notifications
PASS: rejected - SMS number too short
PASS: rejected - SMS number not starting with 0
PASS: rejected - Email with no @
PASS: rejected - Email with no dot after @
PASS: rejected - Email with nothing before @
PASS: rejected - Push token without tok_
PASS: rejected - Push token too short
PASS: rejected - Null recipient
```
## AI use statement
I used AI tools to understand concepts, evaluate the strength of my answers to improve them further, and also to help me correct my errors.
