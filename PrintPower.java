import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PrintPower {
    public static void main(String[] args) {
        printPower(1, 3);
        printPower(2, 3);
        printPower(5, 6);
    }
    public static void printPower(int base, int exponent) {
        if (exponent < 0) {
            System.out.println("Error! Exponent must be positive!");
            return;
        }
        long result = 1;
        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }
        System.out.println(base + " to the power of " + exponent + " is "  + result);
    }
}