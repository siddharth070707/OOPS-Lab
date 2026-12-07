# Experiment 6: Banking System using Interfaces

## Aim
Write a Java program implementing a banking system using a Java interface.

## Program Description
Declares a `Bank` interface (`deposit`, `withdraw`, `checkBalance`) implemented by `Account`, which validates transaction amounts, prevents overdrafts, and formats balances cleanly via `BigDecimal`.

## Source Code
- [`src/main_progs/main_6.java`](src/main_progs/main_6.java)

## Required Dependencies
- Standard JDK (`java.math.BigDecimal`, `java.util.Scanner`)

## Compilation and Execution
```bash
javac -d bin src/main_progs/main_6.java
java -cp bin main_progs.main_6
```

## Output
Saved in [`output/output.txt`](output/output.txt):

```text
Input:
1000
1
500
2
300
3
4

Output:
Enter initial balance: 
1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Deposit successful, Balance = 1500

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Enter amount: Withdrawal successful, Balance = 1200

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Balance = 1200

1.Deposit 2.Withdraw 3.Balance 4.Exit
Enter choice: Exiting
==============================
NAME: VEERLA NIKHIL SIDDHARTH
REG NO: 2117250020503
==============================
```
