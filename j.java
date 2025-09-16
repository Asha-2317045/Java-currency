import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Simple exchange rates example (hardcoded)
        double usdToInr = 82.75;
        double inrToUsd = 1 / usdToInr;

        System.out.println("Enter amount in USD:");
        double amountUsd = sc.nextDouble();

        double convertedInr = amountUsd * usdToInr;
        System.out.println(amountUsd + " USD = " + convertedInr + " INR");

        System.out.println("Enter amount in INR:");
        double amountInr = sc.nextDouble();

        double convertedUsd = amountInr * inrToUsd;
        System.out.println(amountInr + " INR = " + convertedUsd + " USD");

        sc.close();
    }
}
