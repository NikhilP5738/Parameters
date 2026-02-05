import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FindMax {
    public static void main(String[] args){
        int a = 5;
        int b = 17;
        int maxNumber = findMax(a,b);
        System.out.println(maxNumber);
    }
    public static int findMax(int a, int b){
        return Math.max(a, b);
    }
}
