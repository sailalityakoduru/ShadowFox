import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== SHADOWFOX ENHANCED CALCULATOR =====");

        boolean running = true;

        while (running) {
            try {
                showMenu();
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> basicArithmetic();
                    case 2 -> scientificCalc();
                    case 3 -> temperatureConversion();
                    case 4 -> currencyConversion();
                    case 0 -> {
                        System.out.println("Exiting...");
                        running = false;
                    }
                    default -> System.out.println("Invalid option!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter numbers only.");
                sc.nextLine(); // clear buffer
            }
        }

        sc.close();
    }

    static void showMenu() {
        System.out.println("""
                
                --------------------------
                1. Basic Arithmetic
                2. Scientific Calculator
                3. Temperature Conversion
                4. Currency Conversion
                0. Exit
                --------------------------
                Choose option:
                """);
    }

    // ---------------- BASIC ----------------

    static void basicArithmetic() {

        System.out.print("Enter first number: ");
        BigDecimal a = sc.nextBigDecimal();

        System.out.print("Enter second number: ");
        BigDecimal b = sc.nextBigDecimal();

        System.out.print("Operator (+ - * /): ");
        char op = sc.next().charAt(0);

        BigDecimal result;

        switch (op) {
            case '+' -> result = a.add(b);
            case '-' -> result = a.subtract(b);
            case '*' -> result = a.multiply(b);
            case '/' -> {
                if (b.compareTo(BigDecimal.ZERO) == 0)
                    throw new ArithmeticException("Divide by zero");
                result = a.divide(b, 5, RoundingMode.HALF_UP);
            }
            default -> {
                System.out.println("Invalid operator!");
                return;
            }
        }

        System.out.println("Result = " + result);
    }

    // ---------------- SCIENTIFIC ----------------

    static void scientificCalc() {

        System.out.println("""
                1. Square Root
                2. Power
                """);

        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> {
                System.out.print("Enter number: ");
                double n = sc.nextDouble();
                System.out.println("√ = " + Math.sqrt(n));
            }

            case 2 -> {
                System.out.print("Enter base: ");
                double b = sc.nextDouble();

                System.out.print("Enter exponent: ");
                double e = sc.nextDouble();

                System.out.println("Result = " + Math.pow(b, e));
            }

            default -> System.out.println("Invalid!");
        }
    }

    // ---------------- TEMP ----------------

    static void temperatureConversion() {

        System.out.println("""
                1. Celsius to Fahrenheit
                2. Fahrenheit to Celsius
                """);

        int ch = sc.nextInt();

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        if (ch == 1) {
            double f = (temp * 9 / 5) + 32;
            System.out.println("Fahrenheit = " + f);
        } else if (ch == 2) {
            double c = (temp - 32) * 5 / 9;
            System.out.println("Celsius = " + c);
        }
    }

    // ---------------- CURRENCY ----------------

    static void currencyConversion() {

        System.out.println("USD → INR (rate fixed: 83)");

        System.out.print("Enter USD: ");
        BigDecimal usd = sc.nextBigDecimal();

        BigDecimal rate = new BigDecimal("83");

        BigDecimal inr = usd.multiply(rate);

        System.out.println("INR = ₹" + inr);
    }
}

