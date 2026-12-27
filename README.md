Bonsra Vanessa Ohenewaa - 22464441
Link: https://github.com/ohenewaa-v/dcit201-assignment1-java--22464441/tree/main

Question 1
How to run:
cd q1- encapsulation
javac *.java
java WalletTest
Output:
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



Question 1- Encapsulation

Why the class has no setBalance () and no getPin ()

The class has no setBalance () so that the balance cannot be changed to any number easily and the class has no getPin () so that no one can use the pin to withdraw, transfer money or even change the pin.

What could go wrong if balance were public
If balance were public anyone could change the balance without being asked for the pin.




Question2
Output:
Reg: GT-2045-23 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GR-1111-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-3322-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GW-7788-24 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 165.00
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


