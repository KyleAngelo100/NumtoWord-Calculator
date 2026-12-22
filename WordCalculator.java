import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * WordCalc - A Java calculator that displays answers in English words.
 * Example: 1 + 1 = two
 *
 * Features:
 * - Supports +, -, *, /, and % operators
 * - Handles negative numbers (e.g., -5 -> negative five)
 * - Handles decimals (e.g., 3.14 -> three point one four)
 * - Converts whole numbers up to quadrillions into words
 * - Friendly error handling for invalid inputs and division by zero
 */
public class WordCalculator {

    private static final String[] BELOW_TWENTY = {
        "", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
        "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen",
        "seventeen", "eighteen", "nineteen"
    };

    private static final String[] TENS = {
        "", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"
    };

    private static final String[] THOUSANDS = {
        "", "thousand", "million", "billion", "trillion", "quadrillion"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   WordCalc - Numbers-to-Words Calculator");
        System.out.println("========================================");
        System.out.println("Enter an expression like: 1 + 1");
        System.out.println("Supported operators: +  -  *  /  %");
        System.out.println("Type 'exit' or 'quit' to close.\n");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye!");
                break;
            }

            if (input.isEmpty()) {
                continue;
            }

            try {
                // Support both "1 + 1" and compact input like "1+1"
                String normalized = input.replaceAll("\\s+", "");
                String[] parsed = parseExpression(normalized);

                if (parsed == null) {
                    System.out.println("Invalid format. Try something like: 12 + 5");
                    continue;
                }

                BigDecimal num1 = new BigDecimal(parsed[0]);
                String operator = parsed[1];
                BigDecimal num2 = new BigDecimal(parsed[2]);

                BigDecimal result = calculate(num1, num2, operator);
                String wordResult = numberToWords(result);

                System.out.println(num1.stripTrailingZeros().toPlainString() + " "
                        + operator + " "
                        + num2.stripTrailingZeros().toPlainString()
                        + " = " + wordResult);

            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter valid numeric values.");
            }
        }

        scanner.close();
    }

    /**
     * Parses a normalized expression (no spaces) into [operand1, operator, operand2].
     * Handles negative first or second operands (e.g., -5*-2).
     */
    private static String[] parseExpression(String expr) {
        int opIndex = -1;
        for (int i = 1; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/' || c == '%') {
                opIndex = i;
                break;
            }
        }

        if (opIndex == -1 || opIndex == expr.length() - 1) {
            return null;
        }

        String left = expr.substring(0, opIndex);
        String op = String.valueOf(expr.charAt(opIndex));
        String right = expr.substring(opIndex + 1);

        return new String[]{left, op, right};
    }

    /**
     * Performs the arithmetic operation using BigDecimal for accuracy.
     */
    private static BigDecimal calculate(BigDecimal a, BigDecimal b, String operator) {
        switch (operator) {
            case "+":
                return a.add(b);
            case "-":
                return a.subtract(b);
            case "*":
                return a.multiply(b);
            case "/":
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Cannot divide by zero.");
                }
                return a.divide(b, 6, RoundingMode.HALF_UP).stripTrailingZeros();
            case "%":
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Cannot take modulo by zero.");
                }
                return a.remainder(b).stripTrailingZeros();
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Converts a BigDecimal number into its English word representation.
     */
    public static String numberToWords(BigDecimal number) {
        number = number.stripTrailingZeros();

        if (number.compareTo(BigDecimal.ZERO) == 0) {
            return "zero";
        }

        boolean isNegative = number.compareTo(BigDecimal.ZERO) < 0;
        if (isNegative) {
            number = number.abs();
        }

        String plain = number.toPlainString();
        String[] parts = plain.split("\\.");
        long integerPart = Long.parseLong(parts[0]);

        StringBuilder result = new StringBuilder();
        if (isNegative) {
            result.append("negative ");
        }

        if (integerPart == 0) {
            result.append("zero");
        } else {
            result.append(integerToWords(integerPart));
        }

        if (parts.length > 1) {
            result.append(" point");
            String decimalPart = parts[1];
            for (char digit : decimalPart.toCharArray()) {
                int d = digit - '0';
                result.append(" ").append(d == 0 ? "zero" : BELOW_TWENTY[d]);
            }
        }

        return result.toString().trim();
    }

    private static String integerToWords(long num) {
        if (num == 0) {
            return "";
        }

        String words = "";
        int chunkIndex = 0;

        while (num > 0) {
            if (chunkIndex >= THOUSANDS.length) {
                throw new ArithmeticException("Result is too large to convert to words.");
            }
            int chunk = (int) (num % 1000);
            if (chunk != 0) {
                String chunkWords = convertBelowThousand(chunk);
                String scale = THOUSANDS[chunkIndex];
                String part = scale.isEmpty() ? chunkWords : chunkWords + " " + scale;
                words = words.isEmpty() ? part : part + " " + words;
            }
            num /= 1000;
            chunkIndex++;
        }

        return words.trim();
    }

    private static String convertBelowThousand(int num) {
        StringBuilder sb = new StringBuilder();

        if (num >= 100) {
            sb.append(BELOW_TWENTY[num / 100]).append(" hundred");
            num %= 100;
            if (num > 0) {
                sb.append(" ");
            }
        }

        if (num >= 20) {
            sb.append(TENS[num / 10]);
            num %= 10;
            if (num > 0) {
                sb.append("-").append(BELOW_TWENTY[num]);
            }
        } else if (num > 0) {
            sb.append(BELOW_TWENTY[num]);
        }

        return sb.toString();
    }
}
