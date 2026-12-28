# DCIT 201 Assignment 1 – Object-Oriented Programming Principles in Java

- **Name:** Nana Fosu Wiafe 
- **Student ID:** 22453154
- **Repository:** https://github.com/coded-nfw/dcit201-assignment1-java-22453154

## How to Run Each Question

Each question lives in its own folder without `package` statements and can be compiled and run on its own:

- **Question 1 (Encapsulation):** Open `q1-encapsulation/WalletTest.java` and run it (or from `q1-encapsulation/`: `javac *.java && java WalletTest`).
- **Question 2 (Inheritance):** Open `q2-inheritance/VehicleTest.java` and run it (or from `q2-inheritance/`: `javac *.java && java VehicleTest`).
- **Question 3 (Polymorphism):** Open `q3-polymorphism/PayrollTest.java` and run it (or from `q3-polymorphism/`: `javac *.java && java PayrollTest`).
- **Question 4 (Abstraction):** Open `q4-abstraction/NotificationTest.java` and run it (or from `q4-abstraction/`: `javac *.java && java NotificationTest`).

## Outputs

### Question 1 Output (`WalletTest`)
```text
Valid deposit (6000): true
Invalid deposit (-100): false
Withdraw wrong PIN: false
Successful withdraw (1000): true
Transfer 500 to Kwame: true
Withdraw more than balance (9000): false
Withdraw breaking daily limit (4000): false
Change PIN (1234 -> 5678): true
Withdraw with old PIN (should fail): false
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallets:
Ama Mensah (024****567): GHS 4500.00
Kwame Boateng (055****543): GHS 500.00
Ama transactions: 3
Kwame transactions: 1

### Question 2 Output(VehicleTest)
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GR-3456-25 | Capacity: 30 | Company: OA Travel | Wi-Fi: Yes
Fare for 20 km: GHS 82.50

### Question 3 Output (PayrollTest)
S001 | Kofi Annan | Salaried | GHS 4500.00
S002 | Abena Osei | Hourly | GHS 4375.00
S003 | Yaw Manu | Commission | GHS 3500.00
S004 | Efua Darko | Intern | GHS 1200.00

Total Payroll: GHS 13575.00
Default bonus (10%) for Kofi Annan: GHS 450.00
Custom bonus (15%) for Kofi Annan: GHS 675.00

Kofi Annan is on a fixed amount.
Abena Osei worked 170.0 hours.
Yaw Manu sold GHS 15000.00.
Efua Darko is on a fixed amount.

###Question 4 Output (NotificationTest)
--- Sending All ---
[SMS] To: 0241234567 | "Class starts at 8:00 AM." | Cost: GHS 0.05
[SMS] To: 0551234567 | "Dear students, this is a remin..." | Cost: GHS 0.10
[EMAIL] To: student@ug.edu.gh | "Your lab results have been pos..." | Cost: GHS 0.00
[PUSH] To: tok_abcdef123456 | "New announcement in DCIT 201." | Cost: GHS 0.00
[EMAIL] FAILED: Invalid recipient 'invalid-email'
Total Cost: GHS 0.15

--- Scheduling All ---
[SMS] Scheduled for 2026-12-30 09:00 to 0241234567
[SMS] Scheduled for 2026-12-30 09:00 to 0551234567
[EMAIL] Scheduled for 2026-12-30 09:00 to student@ug.edu.gh


Answers to "my README" Questions
Question 1: Encapsulation
MoMoWallet has no setBalance() so external code cannot arbitrarily overwrite or tamper with the wallet balance without going through controlled operations (deposit, withdraw, and transfer) that enforce validation rules, track withdrawnToday against DAILY_LIMIT, and increment transactionCount. It has no getPin() to prevent leaking the user's secret PIN to other classes or logs.

If balance were public, any external class could read or modify it directly—allowing negative or arbitrary balances, bypassing PIN checks and the DAILY_LIMIT of 5000.0, or changing the balance without recording a transaction.

Question 2: Inheritance
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

    Compiler error when trying to override getRegistrationNumber() in Taxi:
    {
	"resource": "/c:/Users/USER/OneDrive - University of Ghana/Desktop/coding/dcit201-assignment1-java-22453154/q2-inheritance/Taxi.java",
	"owner": "_generated_diagnostic_collection_name_#2",
	"code": "errors(1): 22:1-22:40",
	"severity": 8,
	"message": "getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle\n  overridden method is final",
	"startLineNumber": 22,
	"startColumn": 1,
	"endLineNumber": 22,
	"endColumn": 40,
	"modelVersionId": 3,
	"origin": "extHost1"
}
Explanation: getRegistrationNumber() is declared final in Vehicle because a vehicle's registration number is fixed for that vehicle and must not be altered or redefined by subclasses. Marking a method final tells the Java compiler to block any subclass from overriding it.

Question 3: Polymorphism
Compile-time polymorphism (method overloading): Payroll.calculateBonus(Employee e) and Payroll.calculateBonus(Employee e, double percent) have the same method name with different parameter lists. Java chooses which overload to call at compile time based on the arguments passed.

Run-time polymorphism (method overriding): calculatePay() and getRole() in Employee are overridden in subclasses (HourlyEmployee, CommissionEmployee, Intern), and toString() calls getRole() and calculatePay(). Even when iterating over an Employee[] array, Java resolves overridden instance methods dynamically at runtime based on the actual object stored in each element (dynamic method dispatch).


Question 4: Abstraction
Compiler error when trying new Notification(...) in main:
{
	"resource": "/c:/Users/USER/OneDrive - University of Ghana/Desktop/coding/dcit201-assignment1-java-22453154/q4-abstraction/NotificationTest.java",
	"owner": "_generated_diagnostic_collection_name_#2",
	"code": "errors(1): 4:49-4:61",
	"severity": 8,
	"message": "Notification is abstract; cannot be instantiated",
	"startLineNumber": 4,
	"startColumn": 49,
	"endLineNumber": 4,
	"endColumn": 61,
	"modelVersionId": 86,
	"origin": "extHost1"
}
Explanation: Notification is an abstract class because it is an incomplete base type with abstract methods (getChannel(), isValidRecipient(), and getCost()) that only concrete subclasses know how to implement—so Java does not allow instantiating Notification directly.

Notification is an abstract class rather than an interface because all notifications share common state (recipient and message), constructor initialization, getters, and shared template behavior (send()). By contrast, Schedulable is an interface because scheduling (schedule(String dateTime)) is a capability added only to channels that support it (SmsNotification and EmailNotification), while PushNotification does not implement it—and a class can implement multiple interfaces while extending only one class.

AI Tool Usage
I used an AI assistant to help walk through the assignment steps, organize the code structure, troubleshoot editor/compiler issues, and draft this README. I reviewed the code, ran the test programs, verified the outputs and compiler errors, and take full responsibility for understanding every line of code.
