package com.pluralsight;

import java.util.Scanner;

public class FinancialCalculator {
    public static void main(String[] args) {
        java.util.Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Financial Calculators ===");
            System.out.println("1) Mortgage: monthly payment & total interest");
            System.out.println("2) CD Future Value: daily compounding");
            System.out.println("3) Present Value of an Ordinary Annuity");
            System.out.println("0) Exit");
            System.out.print("Choose an option: ");
            int choice = safeInt(sc);

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            switch (choice) {
                case 1 -> mortgage(sc);
                case 2 -> futureValueCD(sc);
                case 3 -> presentValueAnnuity(sc);
                default -> System.out.println("Invalid choice. Please select 0–3.");
            }
        }

        sc.close();
    }

    // ---------- Calculator 1: Mortgage ----------
    // Monthly Payment (M) = P * [ i * (1 + i)^n ] / [ (1 + i)^n - 1 ]
    // where i = (annual rate)/12, n = 12 * years
    // Total Interest = M*n - P
    private static void mortgage(Scanner sc) {
        System.out.println("\n--- Mortgage Calculator ---");
        System.out.print("Principal amount (loan): ");
        double P = safeDouble(sc);

        System.out.print("Annual interest rate (percent, e.g., 7.625): ");
        double rPercent = safeDouble(sc);
        double r = rPercent / 100.0;

        System.out.print("Loan term in years (e.g., 15): ");
        int years = safeInt(sc);

        int n = years * 12;        // total monthly payments
        double i = r / 12.0;       // monthly rate

        double M;                  // monthly payment
        if (Math.abs(i) < 1e-12) { // handle 0% interest
            M = P / n;
        } else {
            double pow = Math.pow(1 + i, n);
            M = P * (i * pow) / (pow - 1);
        }

        double totalInterest = M * n - P;

        System.out.printf("Monthly payment: $%.2f%n", M);
        System.out.printf("Total interest over life: $%.2f%n", totalInterest);
    }

    // ---------- Calculator 2: CD Future Value (daily compounding) ----------
    // FV = P * (1 + r/365)^(365 * t)
    // Total Interest Earned = FV - P
    private static void futureValueCD(Scanner sc) {
        System.out.println("\n--- CD Future Value (Daily Compounding) ---");
        System.out.print("Deposit amount: ");
        double P = safeDouble(sc);

        System.out.print("Annual interest rate (percent, e.g., 1.75): ");
        double rPercent = safeDouble(sc);
        double r = rPercent / 100.0;

        System.out.print("Number of years: ");
        double t = safeDouble(sc);

        int daysPerYear = 365;
        double FV = P * Math.pow(1 + r / daysPerYear, daysPerYear * t);
        double interestEarned = FV - P;

        System.out.printf("Future value: $%.2f%n", FV);
        System.out.printf("Total interest earned: $%.2f%n", interestEarned);
    }

    // ---------- Calculator 3: Present Value of an Ordinary Annuity ----------
    // PV = PMT * [1 - (1 + i)^(-n)] / i
    // where i = (annual rate)/12, n = 12 * years
    private static void presentValueAnnuity(Scanner sc) {
        System.out.println("\n--- Present Value of an Ordinary Annuity ---");
        System.out.print("Monthly payout (PMT): ");
        double PMT = safeDouble(sc);

        System.out.print("Expected annual interest rate (percent, e.g., 2.5): ");
        double rPercent = safeDouble(sc);
        double r = rPercent / 100.0;

        System.out.print("Years to pay out: ");
        int years = safeInt(sc);

        int n = years * 12;
        double i = r / 12.0;

        double PV;
        if (Math.abs(i) < 1e-12) { // handle 0% interest
            PV = PMT * n;
        } else {
            PV = PMT * (1 - Math.pow(1 + i, -n)) / i;
        }

        System.out.printf("Present value needed today: $%.2f%n", PV);
    }

    // ---------- Safe input helpers (beginner-friendly) ----------
    private static int safeInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a whole number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static double safeDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a number: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}

