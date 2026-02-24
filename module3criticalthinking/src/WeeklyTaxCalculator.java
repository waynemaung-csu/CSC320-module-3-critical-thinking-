import java.util.Scanner;

public class WeeklyTaxCalculator {

    public static void main(String[] args) {

        double weeklyIncome;
        double taxRate;
        double taxWithholding;

        Scanner myInput = new Scanner(System.in);

        System.out.println("Weekly Tax Withholding Calculator");
        System.out.println("----------------------------------");

        System.out.print("What is your weekly income? ");
        weeklyIncome = myInput.nextDouble();

        if (weeklyIncome < 500) {
            taxRate = 0.10;
        } else if (weeklyIncome >= 500 && weeklyIncome < 1500) {
            taxRate = 0.15;
        } else if (weeklyIncome >= 1500 && weeklyIncome < 2500) {
            taxRate = 0.20;
        } else {
            taxRate = 0.30;
        }

        taxWithholding = weeklyIncome * taxRate;

        System.out.printf("Your average tax withholding is: $%.2f%n", taxWithholding);
    }
}