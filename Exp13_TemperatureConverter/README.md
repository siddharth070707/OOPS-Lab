# Exp 13 - Temperature converter GUI (Swing)

## Program

```java
// Veerla Nikhil Siddharth
// 2117250020503

import javax.swing.*; import java.awt.*;

public class Task1 {
    static double r(double x) { return Math.round(x * 100.0) / 100.0; }

     public static void main(String[] a) {
         JFrame f = new JFrame("Temperature Converter- Veerla Nikhil Siddharth- 2117250020503");
         f.setLayout(new FlowLayout());

          JTextField t = new JTextField(8);
          JButton b1 = new JButton("C to F"), b2 = new JButton("F to C"), b3 = new JButton("Clear");
          JLabel out = new JLabel("Result:");

          b1.addActionListener(e -> {
              String s = t.getText().trim();
              if (s.isEmpty()) { out.setText("Please enter a temperature value."); return; }
              try {
                  out.setText("Result: " + r(Double.parseDouble(s) * 9 / 5 + 32) + " \u00B0F");
              } catch (NumberFormatException ex) {
                  out.setText("Invalid input! Please enter a numeric value.");
              }
          });

          b2.addActionListener(e -> {
              String s = t.getText().trim();
              if (s.isEmpty()) { out.setText("Please enter a temperature value."); return; }
              try {
                  out.setText("Result: " + r((Double.parseDouble(s) - 32) * 5 / 9) + " \u00B0C");
              } catch (NumberFormatException ex) {
                  out.setText("Invalid input! Please enter a numeric value.");
              }
          });

          b3.addActionListener(e -> { t.setText(""); out.setText("Result:"); });

          f.add(new JLabel("Temperature:")); f.add(t);
          f.add(b1); f.add(b2); f.add(b3); f.add(out);

          f.setSize(500, 180);
          f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          f.setVisible(true);
     }
}
```

## Output

### Test Case 1: Freezing point Celsius to Fahrenheit

- **Input:** Input: `0` | Action: Click `C to F`
- **Expected Output:** `Result: 32.0 °F`
- **Actual Output:** `Result: 32.0 °F`
- **Status:** PASS

![Test Case 1](output/tc01.png)

### Test Case 2: Boiling point Celsius to Fahrenheit

- **Input:** Input: `100` | Action: Click `C to F`
- **Expected Output:** `Result: 212.0 °F`
- **Actual Output:** `Result: 212.0 °F`
- **Status:** PASS

![Test Case 2](output/tc02.png)

### Test Case 3: Negative crossover temperature (-40 C to F)

- **Input:** Input: `-40` | Action: Click `C to F`
- **Expected Output:** `Result: -40.0 °F`
- **Actual Output:** `Result: -40.0 °F`
- **Status:** PASS

![Test Case 3](output/tc03.png)

### Test Case 4: Decimal Celsius to Fahrenheit

- **Input:** Input: `37.5` | Action: Click `C to F`
- **Expected Output:** `Result: 99.5 °F`
- **Actual Output:** `Result: 99.5 °F`
- **Status:** PASS

![Test Case 4](output/tc04.png)

### Test Case 5: Freezing point Fahrenheit to Celsius

- **Input:** Input: `32` | Action: Click `F to C`
- **Expected Output:** `Result: 0.0 °C`
- **Actual Output:** `Result: 0.0 °C`
- **Status:** PASS

![Test Case 5](output/tc05.png)

### Test Case 6: Boiling point Fahrenheit to Celsius

- **Input:** Input: `212` | Action: Click `F to C`
- **Expected Output:** `Result: 100.0 °C`
- **Actual Output:** `Result: 100.0 °C`
- **Status:** PASS

![Test Case 6](output/tc06.png)

### Test Case 7: Decimal Fahrenheit to Celsius

- **Input:** Input: `98.6` | Action: Click `F to C`
- **Expected Output:** `Result: 37.0 °C`
- **Actual Output:** `Result: 37.0 °C`
- **Status:** PASS

![Test Case 7](output/tc07.png)

### Test Case 8: Empty input validation

- **Input:** Input: `<empty>` | Action: Click `C to F`
- **Expected Output:** `Please enter a temperature value.`
- **Actual Output:** `Please enter a temperature value.`
- **Status:** PASS

![Test Case 8](output/tc08.png)

### Test Case 9: Non-numeric invalid input

- **Input:** Input: `abc` | Action: Click `F to C`
- **Expected Output:** `Invalid input! Please enter a numeric value.`
- **Actual Output:** `Invalid input! Please enter a numeric value.`
- **Status:** PASS

![Test Case 9](output/tc09.png)

### Test Case 10: Clear button reset after conversion

- **Input:** Input: `100` -> `C to F` -> Click `Clear`
- **Expected Output:** `Result:`
- **Actual Output:** `Result:`
- **Status:** PASS

![Test Case 10](output/tc10.png)

## How to Run

```bash
javac -d bin src/Task1.java
java -cp bin Task1
```
