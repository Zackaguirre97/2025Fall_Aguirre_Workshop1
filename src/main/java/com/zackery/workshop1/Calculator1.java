package com.zackery.workshop1;

import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        // ** Create a scanner tool to gather user feedback. **
        Scanner scanner = new Scanner(System.in);


        // ** Variable. **
        double principal = 0.0,
                annualInterestRate = 0.0,
                loanLength = 0.0,
                numMonthlyPayments = 0.0,
                monthlyInterestRate = 0.0,
                monthlyPayment = 0.0,
                totalInterest = 0.0;


        // ** Gather user input. **
        // Prompt the user to enter their principal.
        System.out.println("Please enter the principal: ");
        principal = scanner.nextFloat();

        // Prompt the user to enter their interest rate.
        System.out.println("Please enter the annual interest rate: ");
        annualInterestRate = scanner.nextFloat();

        // Prompt the user to enter their loan length.
        System.out.println("Please enter the loan length: ");
        loanLength = scanner.nextFloat();


        // ** Calculation(s) **
        // Calculate the # of monthly payments.
        numMonthlyPayments = (loanLength * 12);

        // Calculate monthly interest rate by dividing the annual interest rate by 12.
        monthlyInterestRate = (annualInterestRate / 12);

        // Calculate the monthly interest rate.
        monthlyPayment = principal * (monthlyInterestRate * Math.pow(1 + monthlyInterestRate, numMonthlyPayments)) /
                (Math.pow(1 + monthlyInterestRate, numMonthlyPayments) - 1);

        // Calculate the total interest.
        totalInterest = (monthlyPayment * numMonthlyPayments) - principal;


        // ** Display the monthly payment amount and total interest. **
        System.out.printf("The calculated monthly payment amount is: $%.2f%n", monthlyPayment);
        System.out.printf("The calculated total interest is: $%.2f", totalInterest);
    }
}
