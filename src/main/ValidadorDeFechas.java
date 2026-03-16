package main;

import java.util.Scanner;

public class ValidadorDeFechas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Validador de Fechas ---");

        System.out.println("--- Ingrese el Dia  ---");
        int day = scanner.nextInt();

        System.out.println("Ingrese el Mes  ---");
        int month = scanner.nextInt();

        System.out.println("Ingrese el Año  ---");
        int year = scanner.nextInt();


        if (isValidDate(day, month, year)) {
            System.out.println("\n La fecha ingresada es Valida");
        } else {
            System.out.println("\n La fecha ingresada no es Valida.");
        }

        scanner.close();
    }

    public static boolean isValidDate(int day, int month, int year) {

        if (year <= 0 || day <= 0 || month > 12 || month <= 0) {
            return false;
        }

        int[] daysPerMonth = {0, 31, isLeapYear(year) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        return day <= daysPerMonth[month];
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

}