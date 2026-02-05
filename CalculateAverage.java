//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class CalculateAverage {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 40;
        int num3 = 70;
        double average = CalculateAverage(num1, num2, num3);
        System.out.println("Average is " + average);

    }
    public static double CalculateAverage(int num1, int num2, int num3){
        return (double) (num1 + num2 + num3) / 3;
    }
}