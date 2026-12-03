package JavaBasics;

import java.util.Scanner;

public class NumberDaysOfMonth {

    private static int parseMonth(String input) {
        if (input == null) {
            return -1;
        }
        String m = input.trim().toLowerCase();
        switch (m) {
            case "1":
            case "january":
            case "jan.":
            case "jan":
                return 1;
            case "2":
            case "february":
            case "feb.":
            case "feb":
                return 2;
            case "3":
            case "march":
            case "mar.":
            case "mar":
                return 3;
            case "4":
            case "april":
            case "apr.":
            case "apr":
                return 4;
            case "5":
            case "may":
                return 5;
            case "6":
            case "june":
            case "jun":
                return 6;
            case "7":
            case "july":
            case "jul":
                return 7;
            case "8":
            case "august":
            case "aug.":
            case "aug":
                return 8;
            case "9":
            case "september":
            case "sept.":
            case "sep":
                return 9;
            case "10":
            case "october":
            case "oct.":
            case "oct":
                return 10;
            case "11":
            case "november":
            case "nov.":
            case "nov":
                return 11;
            case "12":
            case "december":
            case "dec.":
            case "dec":
                return 12;
            default:
                return -1;
        }
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int month = -1;
        while (month == -1) {
            System.out.print("Enter month: ");
            String monthInput = scanner.nextLine();
            month = parseMonth(monthInput);
            if (month == -1) {
                System.out.println("Invalid month. Please enter again.");
            }
        }

        int year = -1;
        while (year < 0) {
            System.out.print("Enter year (non-negative integer): ");
            String yearInput = scanner.nextLine().trim();
            if (!yearInput.matches("\\d+")) {
                System.out.println("Invalid year. Please enter a non-negative number with digits only.");
                continue;
            }
            try {
                year = Integer.parseInt(yearInput);
            } 
            catch (NumberFormatException e) {
                System.out.println("Year is out of range. Please enter again.");
                year = -1;
            }
        }

        int days = getDaysInMonth(month, year);
        System.out.println("Number of days: " + days);

        scanner.close();
    }
}


