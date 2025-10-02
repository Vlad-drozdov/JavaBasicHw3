package app;
/*
Product No 1: smartphone,
total sales for 5 days is EUR 12153,41,
sales by day is EUR 2430,68.
Product No 2: laptop,
total sales for 7 days is EUR 10486,85,
sales by day is EUR 1498,12.
*/


import java.util.Formatter;
import java.util.Scanner;

public class Main {

    static int i = 0;
    static String product;
    static short countOfDays;
    static float totalCost = 0.00f;

    public static void main(String[] args) {
        writeInfo();
        printInfo();
    }

    public static void writeInfo(){
        Scanner scanner = new Scanner(System.in);

        i++;

        System.out.println("Введіть назву продукту: ");
        product = scanner.nextLine();

        System.out.println("Введіть повну суму: ");
        totalCost = scanner.nextFloat();

        System.out.println("Введіть кількість днів: ");
        countOfDays = scanner.nextShort();
    }
    public static void printInfo(){
        System.out.printf("""
                Product No %d: %s,
                total sales for %d days is EUR %.2f,
                sales by day is EUR %.2f.
                %n""", i,product,countOfDays,totalCost,(totalCost/countOfDays));
    }
}