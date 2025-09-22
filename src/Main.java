//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int intialBalance = 5000;
        double INTREST_RATE = .17;
        double monthOne = 0;
        double monthTwo= 0;
        monthOne = intialBalance * INTREST_RATE;
        System.out.println("The intrest due after one month is " + monthOne);
        monthTwo = monthOne * INTREST_RATE;
        System.out.println("The intrest due after two months is " + monthTwo);
    }
}