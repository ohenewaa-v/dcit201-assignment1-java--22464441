Bonsra Vanessa Ohenewaa - 22464441
Link: https://github.com/ohenewaa-v/dcit201-assignment1-java--22464441/tree/main

Question 1
How to run:
cd q1- encapsulation
javac *.java
java WalletTest

Output:
```
Valid deposit (true): true
Deposit of -50 (false): false
Wrong PIN (false): false
Withdraw 500 (true): true
Transfer 300 (true): true
Transfer to self (false): false
Transfer to null (false): false
More than balance (false): false
Over daily limit (false): false
Change PIN, wrong old PIN (false): false
Change PIN, bad new PIN (false): false
Change PIN (true): true
Old PIN no longer works (false): false
New PIN works (true): true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions (5): 5
Kofi's transactions (1): 1
Ama Mensah (024**567): GHS 7190.00
Kofi Boateng (020***\*543): GHS 300.00
```



Question 1- Encapsulation

Why the class has no setBalance () and no getPin ()

The class has no setBalance () so that the balance cannot be changed to any number easily and the class has no getPin () so that no one can use the pin to withdraw, transfer money or even change the pin.

What could go wrong if balance were public
If balance were public anyone could change the balance without being asked for the pin.




Question2
How to run:
cd q2- inheritance
javac \*.java
java VehicleTest


Output:
```
Reg: GT-2045-23 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GR-1111-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-3322-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GW-7788-24 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 165.00
```
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
overridden method is final
1 error

Explanation
This error happens because getRegistrationNumber() is marked final, and a final methods cannot be overridden, which means Taxi cannot write its own version.

How to run:
cd q2- inheritance
javac \*.java
java VehicleTest

Class hierarchy
 ```
 Vehicle
  ├── Trotro
  ├── Taxi
  └── IntercityBus
       └── VipBus
  ```

Question3
How to run:
    cd q3-polymorphism
    javac *.java
    java PayrollTest

Output:
```
S001 | Akua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Arthur | Commission | GHS 3500.00
I004 | Kojo Addo | Intern | GHS 1200.00
Total payroll: GHS 12200.00
Default bonus (10%): GHS 400.00
Custom bonus (15%): GHS 600.00
Akua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Arthur sold GHS 30000.00
Kojo Addo is on a fixed amount
```
Compilation-time polymorphism is shown in Payroll, where the two calculateBonus methods, which have the same name but different parameters

Run-time polymorphism is shown by the subclasses overriding calculatePay() and getRole()

Why each employee prints the correct role
Each employee prints the correct role because java calls getRole() based on the actual object and not the Employee[] array holding it.


Question4
How to run:
    cd q4-abstraction
    javac *.java
    java NotificationTest
Output:
```
SMS to 0241234567: Lectures resume on Monday. (cost GHS 0.05)
Email to ama@st.ug.edu.gh: Your results are ready. (cost GHS 0.00)
Push to tok_abc12345: The library closes at 8pm. (cost GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0209876543: Reminder. Reminder. Reminder. ... (cost GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-10 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-10 09:00
SMS to 0209876543 scheduled for 2027-01-10 09:00
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
                Notification n = new Notification("a", "b");
                                 ^
1 error
```

Explanation:
This error happens because an abstract class is incomplete. This is because some of its methods have no code, so you cannot create an object from it.

Why Notification is an abstract class while Schedulable is an interface.
Notification is an abstract class because all the channels are types of notification and holds shared things such as the recipient, the message and send() which every channel needs while Schedulable is an interface because it only describes something a class can do.

AI Statement: I used claude (AI) to explain the code and corrected errors.

