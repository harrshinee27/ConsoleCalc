# ConsoleCalc

A single-file Java calculator that reads two integers and an operator from the terminal, prints one result and exits.

## Run locally

Install a JDK with `javac` and `java` available on your PATH. Clone the repository with Git or download and extract the source.

```sh
git clone https://github.com/harrshinee27/ConsoleCalc.git
cd ConsoleCalc
javac ConsoleCalc.java
java ConsoleCalc
```

If you downloaded the source, run the last two commands from the folder containing [ConsoleCalc.java](ConsoleCalc.java). No external libraries are required.

## Example

Enter each value on its own line. For example, dividing 17 by 5 gives the following interaction.

```text
Enter first number:
17
Enter the operators(+,-,*,/):
/
Enter the second number:
5
Result: 3
```

Java integer division drops the fractional part toward zero.

## Manual checks

Start a new run with `java ConsoleCalc` for each row.

| First integer | Operator | Second integer | Expected final output |
|---:|:---:|---:|---|
| 8 | + | 4 | Result: 12 |
| 4 | - | 9 | Result: -5 |
| -3 | * | 6 | Result: -18 |
| -7 | / | 2 | Result: -3 |
| 9 | / | 0 | Undefined Value |

## Implementation and limits

The main method uses `Scanner.nextInt()` for the operands. It consumes the remaining newline before reading the operator with `nextLine()`. An if/else chain compares the operator using `String.equals()` and checks the divisor before division.

Use the exact operator without spaces. Unsupported operators produce no result message. Non-integer input can stop the program with an input mismatch. Calculations use Java's 32-bit signed integers without overflow checks.
