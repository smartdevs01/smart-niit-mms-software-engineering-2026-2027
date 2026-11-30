package com.mycompany.multiplefunction1;

import java.util.Scanner;

public class Multiplefunction1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int option;

        System.out.println("========== MULTIPLE FUNCTIONS ==========");
        System.out.println("Press 1 to calculate Simple Calculator");
        System.out.println("Press 2 to calculate Simple Interest");
        System.out.println("Press 3 to calculate Average of 3 Numbers");
        System.out.println("Press 4 to calculate Average of 4 Numbers");
        System.out.println("Press 5 to calculate Average of 5 Numbers");
        System.out.println("Press 6 to calculate Area of Circle");
        System.out.println("Press 7 to calculate Circumference of Circle");
        System.out.println("Press 8 to Deduct 5% from Staff Salary");
        System.out.println("Press 9 to calculate Velocity");
        System.out.println("Press 10 to calculate Price of 50 Mangoes");
        System.out.println("Press 11 to find Highest of 2 Numbers");
        System.out.println("Press 12 to find Highest of 3 Numbers");
        System.out.println("Press 13 to find Highest of 4 Numbers");
        System.out.println("Press 14 to find Highest of 5 Numbers");
        System.out.println("Press 15 to calculate Quadratic Equation");
        System.out.println("Press 16 to calculate Determinant 2 by 2");
        System.out.println("Press 17 to calculate Determinant 3 by 3");
        System.out.println("Press 18 to calculate Boyle's Law");
        System.out.println("Press 19 to calculate Loan Repayment");
        System.out.println("========================================");

        System.out.print("Enter any of the options: ");
        option = input.nextInt();

        if (option == 1) {

            double firstNumber, secondNumber, result;
            int op;

            System.out.println("SIMPLE CALCULATOR");

            System.out.print("Enter First Number: ");
            firstNumber = input.nextDouble();

            System.out.println("Press 1 for Addition (+)");
            System.out.println("Press 2 for Subtraction (-)");
            System.out.println("Press 3 for Multiplication (*)");
            System.out.println("Press 4 for Division (/)");
            System.out.print("Enter Operator: ");
            op = input.nextInt();

            System.out.print("Enter Second Number: ");
            secondNumber = input.nextDouble();

            if (op == 1) {
                result = firstNumber + secondNumber;
                System.out.println("Result = " + result);

            } else if (op == 2) {
                result = firstNumber - secondNumber;
                System.out.println("Result = " + result);

            } else if (op == 3) {
                result = firstNumber * secondNumber;
                System.out.println("Result = " + result);

            } else if (op == 4) {

                if (secondNumber == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    result = firstNumber / secondNumber;
                    System.out.println("Result = " + result);
                }

            } else {
                System.out.println("Invalid Operator Entered.");
            }

        } else if (option == 2) {

            double principal, rate, time, simpleInterest;

            System.out.println("SIMPLE INTEREST");

            System.out.print("Enter Principal: ");
            principal = input.nextDouble();

            System.out.print("Enter Rate: ");
            rate = input.nextDouble();

            System.out.print("Enter Time: ");
            time = input.nextDouble();

            if (principal < 0 || rate < 0 || time < 0) {
                System.out.println("Values cannot be negative.");
            } else {
                simpleInterest = (principal * rate * time) / 100;
                System.out.println("Simple Interest = " + simpleInterest);
            }

        } else if (option == 3) {

            double n1, n2, n3, average;

            System.out.println("AVERAGE OF THREE NUMBERS");

            System.out.print("Enter First Number: ");
            n1 = input.nextDouble();

            System.out.print("Enter Second Number: ");
            n2 = input.nextDouble();

            System.out.print("Enter Third Number: ");
            n3 = input.nextDouble();

            average = (n1 + n2 + n3) / 3;

            System.out.println("Average = " + average);

        } else if (option == 4) {

            double n1, n2, n3, n4, average;

            System.out.println("AVERAGE OF FOUR NUMBERS");

            System.out.print("Enter First Number: ");
            n1 = input.nextDouble();

            System.out.print("Enter Second Number: ");
            n2 = input.nextDouble();

            System.out.print("Enter Third Number: ");
            n3 = input.nextDouble();

            System.out.print("Enter Fourth Number: ");
            n4 = input.nextDouble();

            average = (n1 + n2 + n3 + n4) / 4;

            System.out.println("Average = " + average);

        } else if (option == 5) {

            double n1, n2, n3, n4, n5, average;

            System.out.println("AVERAGE OF FIVE NUMBERS");

            System.out.print("Enter First Number: ");
            n1 = input.nextDouble();

            System.out.print("Enter Second Number: ");
            n2 = input.nextDouble();

            System.out.print("Enter Third Number: ");
            n3 = input.nextDouble();

            System.out.print("Enter Fourth Number: ");
            n4 = input.nextDouble();

            System.out.print("Enter Fifth Number: ");
            n5 = input.nextDouble();

            average = (n1 + n2 + n3 + n4 + n5) / 5;

            System.out.println("Average = " + average);

        } else if (option == 6) {

            double radius, area;

            System.out.println("AREA OF CIRCLE");

            System.out.print("Enter Radius: ");
            radius = input.nextDouble();

            if (radius < 0) {
                System.out.println("Radius cannot be negative.");
            } else {
                area = 3.1416 * radius * radius;
                System.out.println("Area of Circle = " + area);
            }

        } else if (option == 7) {

            double radius, circumference;

            System.out.println("CIRCUMFERENCE OF CIRCLE");

            System.out.print("Enter Radius: ");
            radius = input.nextDouble();

            if (radius < 0) {
                System.out.println("Radius cannot be negative.");
            } else {
                circumference = 2 * 3.1416 * radius;
                System.out.println("Circumference = " + circumference);
            }

        } else if (option == 8) {

            double salary, deduction, newSalary;

            System.out.println("STAFF SALARY DEDUCTION");

            System.out.print("Enter Salary: ");
            salary = input.nextDouble();

            if (salary < 0) {
                System.out.println("Salary cannot be negative.");
            } else {
                deduction = salary * 5 / 100;
                newSalary = salary - deduction;

                System.out.println("Deduction = " + deduction);
                System.out.println("New Salary = " + newSalary);
            }

        } else if (option == 9) {

            double distance, time, velocity;

            System.out.println("VELOCITY CALCULATOR");

            System.out.print("Enter Distance: ");
            distance = input.nextDouble();

            System.out.print("Enter Time: ");
            time = input.nextDouble();

            if (time <= 0) {
                System.out.println("Time must be greater than zero.");
            } else {
                velocity = distance / time;
                System.out.println("Velocity = " + velocity);
            }

        } else if (option == 10) {

            double priceOne, totalPrice;

            System.out.println("PRICE OF 50 MANGOES");

            System.out.print("Enter Price of One Mango: ");
            priceOne = input.nextDouble();

            if (priceOne < 0) {
                System.out.println("Price cannot be negative.");
            } else {
                totalPrice = priceOne * 50;
                System.out.println("Price of 50 Mangoes = " + totalPrice);
            }

        } else if (option == 11) {

            double n1, n2;

            System.out.println("HIGHEST OF TWO NUMBERS");

            System.out.print("Enter First Number: ");
            n1 = input.nextDouble();

            System.out.print("Enter Second Number: ");
            n2 = input.nextDouble();

            if (n1 > n2) {
                System.out.println("Highest Number = " + n1);
            } else if (n2 > n1) {
                System.out.println("Highest Number = " + n2);
            } else {
                System.out.println("Both Numbers are Equal.");
            }

        } else if (option == 12) {

            double n1, n2, n3;

            System.out.println("HIGHEST OF THREE NUMBERS");

            System.out.print("Enter First Number: ");
            n1 = input.nextDouble();

            System.out.print("Enter Second Number: ");
            n2 = input.nextDouble();

            System.out.print("Enter Third Number: ");
            n3 = input.nextDouble();

            double highest = Math.max(n1, Math.max(n2, n3));

            System.out.println("Highest Number = " + highest);

        } else if (option == 13) {

            double n1, n2, n3, n4;

            System.out.println("HIGHEST OF FOUR NUMBERS");

            System.out.print("Enter First Number: ");
            n1 = input.nextDouble();

            System.out.print("Enter Second Number: ");
            n2 = input.nextDouble();

            System.out.print("Enter Third Number: ");
            n3 = input.nextDouble();

            System.out.print("Enter Fourth Number: ");
            n4 = input.nextDouble();

            double highest = Math.max(Math.max(n1, n2),
                    Math.max(n3, n4));

            System.out.println("Highest Number = " + highest);

        } else if (option == 14) {

            double n1, n2, n3, n4, n5;

            System.out.println("HIGHEST OF FIVE NUMBERS");

            System.out.print("Enter First Number: ");
            n1 = input.nextDouble();

            System.out.print("Enter Second Number: ");
            n2 = input.nextDouble();

            System.out.print("Enter Third Number: ");
            n3 = input.nextDouble();

            System.out.print("Enter Fourth Number: ");
            n4 = input.nextDouble();

            System.out.print("Enter Fifth Number: ");
            n5 = input.nextDouble();

            double highest = Math.max(
                    Math.max(n1, n2),
                    Math.max(n3, Math.max(n4, n5))
            );

            System.out.println("Highest Number = " + highest);

        } else if (option == 15) {

            double a, b, c, d, x1, x2;

            System.out.println("QUADRATIC EQUATION");

            System.out.print("Enter a: ");
            a = input.nextDouble();

            System.out.print("Enter b: ");
            b = input.nextDouble();

            System.out.print("Enter c: ");
            c = input.nextDouble();

            if (a == 0) {
                System.out.println("a cannot be zero in a quadratic equation.");
            } else {

                d = b * b - 4 * a * c;

                if (d > 0) {
                    x1 = (-b + Math.sqrt(d)) / (2 * a);
                    x2 = (-b - Math.sqrt(d)) / (2 * a);

                    System.out.println("Root 1 = " + x1);
                    System.out.println("Root 2 = " + x2);

                } else if (d == 0) {
                    x1 = -b / (2 * a);
                    System.out.println("Both Roots = " + x1);

                } else {
                    System.out.println("No real roots.");
                }
            }

        } else if (option == 16) {

            double a, b, c, d, determinant;

            System.out.println("DETERMINANT OF 2 BY 2 MATRIX");

            System.out.print("Enter a: ");
            a = input.nextDouble();

            System.out.print("Enter b: ");
            b = input.nextDouble();

            System.out.print("Enter c: ");
            c = input.nextDouble();

            System.out.print("Enter d: ");
            d = input.nextDouble();

            determinant = (a * d) - (b * c);

            System.out.println("Determinant = " + determinant);

        } else if (option == 17) {

            double a, b, c, d, e, f, g, h, i;
            double determinant;

            System.out.println("DETERMINANT OF 3 BY 3 MATRIX");

            System.out.print("Enter a: ");
            a = input.nextDouble();

            System.out.print("Enter b: ");
            b = input.nextDouble();

            System.out.print("Enter c: ");
            c = input.nextDouble();

            System.out.print("Enter d: ");
            d = input.nextDouble();

            System.out.print("Enter e: ");
            e = input.nextDouble();

            System.out.print("Enter f: ");
            f = input.nextDouble();

            System.out.print("Enter g: ");
            g = input.nextDouble();

            System.out.print("Enter h: ");
            h = input.nextDouble();

            System.out.print("Enter i: ");
            i = input.nextDouble();

            determinant = a * (e * i - f * h)
                    - b * (d * i - f * g)
                    + c * (d * h - e * g);

            System.out.println("Determinant = " + determinant);

        } else if (option == 18) {

            double initialPressure, initialVolume;
            double finalPressure, finalVolume;
            int op;

            System.out.println("BOYLE'S LAW");
            System.out.println("P1V1 = P2V2");

            System.out.println("Press 1 to Calculate Initial Pressure");
            System.out.println("Press 2 to Calculate Initial Volume");
            System.out.println("Press 3 to Calculate Final Pressure");
            System.out.println("Press 4 to Calculate Final Volume");

            System.out.print("Enter Option: ");
            op = input.nextInt();

            if (op == 1) {

                System.out.print("Enter Final Pressure: ");
                finalPressure = input.nextDouble();

                System.out.print("Enter Initial Volume: ");
                initialVolume = input.nextDouble();

                System.out.print("Enter Final Volume: ");
                finalVolume = input.nextDouble();

                if (initialVolume == 0) {
                    System.out.println("Initial Volume cannot be zero.");
                } else {
                    initialPressure = (finalPressure * finalVolume) / initialVolume;
                    System.out.println("Initial Pressure = " + initialPressure);
                }

            } else if (op == 2) {

                System.out.print("Enter Initial Pressure: ");
                initialPressure = input.nextDouble();

                System.out.print("Enter Final Pressure: ");
                finalPressure = input.nextDouble();

                System.out.print("Enter Final Volume: ");
                finalVolume = input.nextDouble();

                if (initialPressure == 0) {
                    System.out.println("Initial Pressure cannot be zero.");
                } else {
                    initialVolume = (finalPressure * finalVolume) / initialPressure;
                    System.out.println("Initial Volume = " + initialVolume);
                }

            } else if (op == 3) {

                System.out.print("Enter Initial Pressure: ");
                initialPressure = input.nextDouble();

                System.out.print("Enter Initial Volume: ");
                initialVolume = input.nextDouble();

                System.out.print("Enter Final Volume: ");
                finalVolume = input.nextDouble();

                if (finalVolume == 0) {
                    System.out.println("Final Volume cannot be zero.");
                } else {
                    finalPressure = (initialPressure * initialVolume) / finalVolume;
                    System.out.println("Final Pressure = " + finalPressure);
                }

            } else if (op == 4) {

                System.out.print("Enter Initial Pressure: ");
                initialPressure = input.nextDouble();

                System.out.print("Enter Initial Volume: ");
                initialVolume = input.nextDouble();

                System.out.print("Enter Final Pressure: ");
                finalPressure = input.nextDouble();

                if (finalPressure == 0) {
                    System.out.println("Final Pressure cannot be zero.");
                } else {
                    finalVolume = (initialPressure * initialVolume) / finalPressure;
                    System.out.println("Final Volume = " + finalVolume);
                }

            } else {
                System.out.println("Invalid Option.");
            }

        } else if (option == 19) {

            double loanAmount, monthlyRepayment, totalInterest, totalPayment, monthlyInterest, totalMonthlyRepayment, totalLoan;
            int loanDuration;

            System.out.println("LOAN APP");

            try {

                System.out.print("Enter loan amount: ");
                loanAmount = input.nextDouble();

                System.out.print("Enter duration in months: ");
                loanDuration = input.nextInt();

                if (loanAmount <= 0 || loanDuration <= 0) {
                    System.out.println("Invalid input. Please enter values greater than zero.");
                    return;
                }

                monthlyRepayment = loanAmount / loanDuration;
                totalLoan = loanAmount;
                totalInterest = 0;
                totalPayment = 0;

                System.out.println("\nMONTHLY REPAYMENT BREAKDOWN");

                System.out.printf("%-7s %-12s %-12s %-12s%n",
                        "Month", "Principal", "Interest", "Payment");

                for (int month = 1; month <= loanDuration; month++) {

                    monthlyInterest = (1.5 / 100) * totalLoan;
                    totalMonthlyRepayment = monthlyRepayment + monthlyInterest;

                    totalInterest = totalInterest + monthlyInterest;
                    totalPayment = totalPayment + totalMonthlyRepayment;

                    totalLoan = totalLoan - monthlyRepayment;

                    System.out.printf("%-7d %-12.2f %-12.2f %-12.2f%n",
                            month, monthlyRepayment, monthlyInterest, totalMonthlyRepayment);
                }

                System.out.println("-----------------------------------------------");
                System.out.printf("Loan Amount:     NGN %.2f%n", loanAmount);
                System.out.printf("Total Interest:  NGN %.2f%n", totalInterest);
                System.out.printf("Total Repayment: NGN %.2f%n", totalPayment);

            } catch (Exception e) {
                System.out.println("Invalid input! Please enter numbers only.");

                System.out.println("\nERROR: Invalid input!");
                System.out.println("Please enter numbers only.");

            }
        }
    }
}
