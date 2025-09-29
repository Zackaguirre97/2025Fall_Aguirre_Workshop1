package com.zackery.workshop1;

import java.util.Scanner;

public class Calculator3 {
    public static void main(String[] args) {
        // ** Create the scanner to gather user input. **
        Scanner scanner = new Scanner(System.in);


        // ** Variables. **
        double monthlyPayout = 0.0,
                annualInterestRate = 0.0,
                monthlyInterestRate = 0.0,
                yearsToPay = 0.0,
                monthsToPay = 0.0,
                presentValue = 0.0;


        // ** Gather user input. **
        // Prompt the user to enter the monthly payout.
        System.out.println("Monthly Payout Amount: ");
        monthlyPayout = scanner.nextDouble();

        // Prompt the user to enter the expected interest rate.
        System.out.println("Expected Interest Rate: ");
        annualInterestRate = scanner.nextDouble() / 100;

        // Prompt the user to enter the years to pay.
        System.out.println("Payout Term (years): ");
        yearsToPay = scanner.nextDouble();


        // ** Calculations **
        // Calculate the monthly interest rate.
        monthlyInterestRate = annualInterestRate / 12;

        // Calculate the number of monthly payments.
        monthsToPay = yearsToPay * 12;

        // Calculate the present value.
        presentValue = monthlyPayout * ((1 - Math.pow((1 + monthlyInterestRate), (-1 * monthsToPay))) / monthlyInterestRate);


        // ** Display the present value.
        System.out.printf("Present Value: $%.2f", presentValue);
    }
}
