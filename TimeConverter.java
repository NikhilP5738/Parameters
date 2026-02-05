//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TimeConverter {
    public static void main(String[] args) {
        int hours1 = 3;
        int minutes1 = convertMinutesToHours(hours1);
        System.out.println(minutes1);
        int hours2 = 5;
        int minutes2 = convertMinutesToHours(hours2);
        System.out.println(minutes2);
        int hours3 = 10;
        int minutes3 = convertMinutesToHours(hours3);
        System.out.println(minutes3);
    }
    public static int convertMinutesToHours(int minutes){
        return minutes * 60;
    }
}