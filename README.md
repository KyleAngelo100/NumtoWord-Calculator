# NumtoWord-Calculator
A Java console calculator that converts math results into English words (e.g., 1 + 1 = two). Supports decimals, negative numbers, and large values.

# WordCalc

A Java console calculator that converts math results into English words (e.g., `1 + 1 = two`).

## Features
- **Supported Operators:** `+`, `-`, `*`, `/`, and `%`
- **Flexible Input:** Works with or without spaces (`1 + 1`, `1+1`, `-5 * 2`)
- **Negative Numbers:** Outputs negative results naturally (e.g., `negative five`)
- **Decimal Support:** Uses `BigDecimal` for accuracy and spells out decimals (e.g., `three point one four`)
- **Large Numbers:** Converts whole numbers up to quadrillions into words
- **Error Handling:** Handles division by zero and invalid inputs gracefully

## Requirements
- Java Development Kit (JDK) 8 or higher

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/KyleAngelo100/WordCalc.git
   cd WordCalc
   ```
2. Compile the Java file:
   ```bash
   javac WordCalculator.java
   ```
3. Run the program:
   ```bash
   java WordCalculator
   ```

## Example Usage
```text
========================================
   WordCalc - Numbers-to-Words Calculator
========================================
Enter an expression like: 1 + 1
Supported operators: +  -  *  /  %
Type 'exit' or 'quit' to close.

> 1 + 1
1 + 1 = two
> 10 / 4
10 / 4 = two point five
> 5 - 12
5 - 12 = negative seven
> quit

Goodbye!
```
