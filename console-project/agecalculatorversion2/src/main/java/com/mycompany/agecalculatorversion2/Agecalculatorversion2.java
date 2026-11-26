/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.agecalculatorversion2;

import java.util.Scanner;
import java.time.LocalDate;

public class Agecalculatorversion2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        LocalDate today = LocalDate.now();

        System.out.println();
        System.out.println("===== AGE CALCULATOR =====");
        System.out.println("Today's date: " + today);

        int birthYear;
        int birthMonth;
        int birthDay;
        int currentYear = today.getYear();
        int currentMonth = today.getMonthValue();
        int currentDay = today.getDayOfMonth();

        System.out.print("Enter your birth year: ");
        birthYear = input.nextInt();

        System.out.print("Enter your birth month (1-12): ");
        birthMonth = input.nextInt();

        System.out.print("Enter your birth day: ");
        birthDay = input.nextInt();

        if (birthMonth < 1 || birthMonth > 12) {

            System.out.println("Invalid birth month.");

        } else {

            int daysInBirthMonth = 31;

            if (birthMonth == 4 || birthMonth == 6
                    || birthMonth == 9 || birthMonth == 11) {

                daysInBirthMonth = 30;

            } else if (birthMonth == 2) {
                if (birthYear % 400 == 0) {
                    daysInBirthMonth = 29;
                } else if (birthYear % 100 == 0) {
                    daysInBirthMonth = 28;
                } else if (birthYear % 4 == 0) {
                    daysInBirthMonth = 29;
                } else {
                    daysInBirthMonth = 28;
                }
            }

            if (birthDay < 1 || birthDay > daysInBirthMonth) {

                System.out.println("Invalid birth day.");

            } else if (birthYear < 1 || birthYear > currentYear) {

                System.out.println("Invalid birth year.");

            } else {

                LocalDate birthDate = LocalDate.of(
                        birthYear, birthMonth, birthDay
                );

                if (birthDate.isAfter(today)) {

                    System.out.println(
                            "Your birth date cannot be in the future."
                    );

                } else {

                    System.out.println("Date of birth: " + birthDate);

                    int ageYears = currentYear - birthYear;
                    int ageMonths = currentMonth - birthMonth;
                    int ageDays = currentDay - birthDay;

                    int previousMonth = currentMonth - 1;
                    int previousMonthYear = currentYear;

                    if (previousMonth == 0) {
                        previousMonth = 12;
                        previousMonthYear = currentYear - 1;
                    }

                    int daysInPreviousMonth = 31;

                    if (previousMonth == 4 || previousMonth == 6
                            || previousMonth == 9 || previousMonth == 11) {

                        daysInPreviousMonth = 30;

                    } else if (previousMonth == 2) {

                        if (previousMonthYear % 400 == 0) {
                            daysInPreviousMonth = 29;
                        } else if (previousMonthYear % 100 == 0) {
                            daysInPreviousMonth = 28;
                        } else if (previousMonthYear % 4 == 0) {
                            daysInPreviousMonth = 29;
                        } else {
                            daysInPreviousMonth = 28;
                        }
                    }

                    if (ageDays < 0) {
                        ageMonths = ageMonths - 1;
                        ageDays = ageDays + daysInPreviousMonth;
                    }

                    if (ageMonths < 0) {
                        ageYears = ageYears - 1;
                        ageMonths = ageMonths + 12;
                    }

                    System.out.println();
                    System.out.println("===== YOUR AGE RESULT =====");

                    System.out.println("Years: " + ageYears);
                    System.out.println("Months: " + ageMonths);
                    System.out.println("Days: " + ageDays);

                    System.out.println("Your age is "
                            + ageYears + " years, "
                            + ageMonths + " months, and "
                            + ageDays + " days.");
                }
            }
        }

    }
}
