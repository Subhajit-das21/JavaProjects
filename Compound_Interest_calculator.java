package Projecttt;/*
 * ─────────────────────────────────────────────────────────────
 *  COMPOUND‑INTEREST FORMULAS
 *  --------------------------
 *      A = P × (1 + r / n)^(n × t)
 *          where
 *              A = final amount (principal + interest)
 *              P = principal (initial investment)
 *              r = annual nominal rate  (decimal, e.g. 5 % → 0.05)
 *              n = number of compounding periods per year
 *              t = time in years
 *
 *      Compound Interest (CI) = A − P
 *
 *  For monthly compounding at 5% for 2years on ₹10000:
 *      A = 10000 × (1 + 0.05 / 12)^(12 × 2)  ➜  ₹11047.13
 *      CI = 11047.13 − 10000               ➜  ₹1047.13
 * ───

 */


import java.util.Scanner;

public class Compound_Interest_calculator {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // 🔹 Input values
        System.out.print("Enter Principal (P): ");
        double principal = scanner.nextDouble();

        System.out.print("Enter Annual Interest Rate (in %): ");
        double ratePercent = scanner.nextDouble();

        System.out.print("Enter Time in years (t): ");
        double time = scanner.nextDouble();

        System.out.print("Enter number of times interest is compounded per year (n): ");
        int n = scanner.nextInt();

        // 🔸 Convert rate to decimal
        double rate = ratePercent / 100;

        // 🔸 Compound Interest Formula: A = P * (1 + r/n)^(n*t)
        double amount = principal * Math.pow((1 + rate / n), n * time);

        // 🔸 Compound Interest = A - P
        double compoundInterest = amount - principal;

        // 🔹 Print results
        System.out.printf("Final Amount (A): $%.2f%n", amount);
        System.out.printf("Compound Interest: $%.2f%n", compoundInterest);

        scanner.close();
    }
}
