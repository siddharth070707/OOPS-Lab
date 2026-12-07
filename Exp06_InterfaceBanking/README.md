# Exp 06 - Banking system using interfaces

## Program

```java
package main_progs;
import java.math.BigDecimal;
import java.util.Scanner;

// Name: VEERLA NIKHIL SIDDHARTH
// Register Number: 2117250020503

interface Bank {
    void deposit(double amount);
    void withdraw(double amount);
    void checkBalance();
}

class Account implements Bank {
    private double balance;

     public Account(double balance) {
         this.balance = balance;
     }

     private String formatBalance(double val) {
         if (val == (long) val) {
             return String.format("%d", (long) val);
         } else {
             return BigDecimal.valueOf(val).stripTrailingZeros().toPlainString();
         }
     }

     public void deposit(double amount) {
         if (amount <= 0) {
             System.out.println("Invalid deposit amount");
         } else {
             balance += amount;
             System.out.println("Deposit successful, Balance = " + formatBalance(balance));
         }
     }

     public void withdraw(double amount) {
         if (amount <= 0) {
             System.out.println("Invalid withdrawal amount");
         } else if (amount > balance) {
             System.out.println("Insufficient balance");
         } else {
             balance -= amount;
             System.out.println("Withdrawal successful, Balance = " + formatBalance(balance));
         }
     }

     public void checkBalance() {
         System.out.println("Balance = " + formatBalance(balance));
     }
}

public class main_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

          System.out.print("Enter initial balance: ");
          Bank acc = new Account(sc.nextDouble());

          while (true) {
              System.out.print("\n1.Deposit 2.Withdraw 3.Balance 4.Exit\nEnter choice: ");
              int choice = sc.nextInt();

                if (choice == 1) {
                    System.out.print("Enter amount: ");
                    acc.deposit(sc.nextDouble());

                } else if (choice == 2) {
                    System.out.print("Enter amount: ");
                    acc.withdraw(sc.nextDouble());
                } else if (choice == 3) {
                    acc.checkBalance();
                } else if (choice == 4) {
                    System.out.println("Exiting");
                    break;
                } else {
                    System.out.println("Invalid choice");
                }
          }

          System.out.println("==============================");
          System.out.println("NAME: VEERLA NIKHIL SIDDHARTH");
          System.out.println("REG NO: 2117250020503");
          System.out.println("==============================");

          sc.close();
     }
}
```

## Output

### Test Case 1: Check initial balance and exit

- **Input:** `1000 | 3 | 4`
- **Expected Output:** Balance = 1000
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Balance = 1000

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 2: Zero initial balance boundary

- **Input:** `0 | 3 | 4`
- **Expected Output:** Balance = 0
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Balance = 0

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 3: Valid deposit transaction

- **Input:** `1000 | 1 | 500 | 4`
- **Expected Output:** Deposit successful, Balance = 1500
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Deposit successful, Balance = 1500

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 4: Decimal deposit and withdrawal

- **Input:** `100.50 | 1 | 25.25 | 2 | 50.75 | 4`
- **Expected Output:** Deposit to 125.75, withdraw to 75
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Deposit successful, Balance = 125.75

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Withdrawal successful, Balance = 75

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 5: Invalid negative deposit

- **Input:** `1000 | 1 | -100 | 4`
- **Expected Output:** Invalid deposit amount
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Invalid deposit amount

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 6: Invalid zero deposit boundary

- **Input:** `1000 | 1 | 0 | 4`
- **Expected Output:** Invalid deposit amount
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Invalid deposit amount

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 7: Valid partial withdrawal

- **Input:** `1000 | 2 | 400 | 4`
- **Expected Output:** Withdrawal successful, Balance = 600
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Withdrawal successful, Balance = 600

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 8: Exact full-balance withdrawal boundary

- **Input:** `500 | 2 | 500 | 3 | 4`
- **Expected Output:** Withdrawal successful, Balance = 0
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Withdrawal successful, Balance = 0

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Balance = 0

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 9: Overdraft withdrawal rejection

- **Input:** `500 | 2 | 800 | 4`
- **Expected Output:** Insufficient balance
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Insufficient balance

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

### Test Case 10: Negative withdrawal and invalid menu choice

- **Input:** `500 | 2 | -50 | 9 | 4`
- **Expected Output:** Invalid withdrawal amount and Invalid choice
- **Status:** PASS

**Actual Output:**
```text
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Invalid withdrawal amount

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Invalid choice

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```

## How to Run

```bash
javac -d bin src/main_progs/main_6.java
java -cp bin main_progs.main_6
```
