package com.zackery.workshop1;

// Import Scanner for gathering user input.
import java.util.Scanner;

// Future value calculator
public class Calculator2 {
    public static void main(String[] args) {
        // ** Create a scanner to gather user input. **
        Scanner scanner = new Scanner(System.in);


        // ** Variables. **
        double deposit = 0.0,
                annualInterestRate = 0.0,
                dailyInterestRate = 0.0,
                numYears = 0.0,
                totalDays = 0.0,
                futureValue = 0.0,
                totalInterestEarned = 0.0;


        // ** Get user input. **
        // Prompt the user to enter the deposit amount.
        System.out.println("Deposit: ");
        deposit = scanner.nextDouble();

        // Prompt the user to enter the annual interest rate.
        System.out.println("Annual Interest Rate: ");
        annualInterestRate = scanner.nextDouble();

        // Prompt the user to enter the number of years.
        System.out.println("Years: ");
        numYears = scanner.nextDouble();


        // ** Calculations. **
        // Calculate the daily interest rate and total number of days.
        dailyInterestRate = annualInterestRate / 365;
        totalDays = numYears * 365;

        // Calculate the future value & total interest earned.
        futureValue = deposit * Math.pow((1 + dailyInterestRate), totalDays);
        totalInterestEarned = futureValue - deposit;


        // ** Display the calculated future value and total interest earned. **
        // Future value.
        System.out.printf("Future value: $%.2f%n", futureValue);
        // Total interest earned.
        System.out.printf("Total interest earned: $%.2f%n", totalInterestEarned);
    }
}
