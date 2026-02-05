//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PriceCalculator {
    public static void main(String[] args) {
        double price = 32.50;
        int quantity = 3;
        double Total = PriceCalculator(price, quantity);
        System.out.println(Total);

    }
    public static double PriceCalculator(double price, int quantity) {
        return price * quantity;
    }
}