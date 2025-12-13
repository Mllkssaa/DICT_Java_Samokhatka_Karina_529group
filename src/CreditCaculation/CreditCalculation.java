package CreditCaculation;
import java.util.Scanner;

public class CreditCalculation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the loan principal: ");
        int principal = sc.nextInt();

        System.out.print("""
                What do you want to calculate?
                type "n" for number of monthly payments,
                type "a" for annuity monthly payment amount,
                type "p" for loan principal:""");

        String choice = sc.next();

        System.out.println("Enter the loan principal: ");
        double principal1 = sc.nextDouble();

        double payment = 0;
        int periods = 0;

        if (choice.equals("a")) {
            System.out.print("Enter the monthly payment: ");
            payment = sc.nextInt();
        }

        if (choice.equals("n")) {
            System.out.print("Enter the number of periods: ");
            periods = sc.nextInt();
        }

        System.out.println("Enter the loan interest: ");
        double interest = sc.nextDouble();

        double i = interest / (12 * 100);

        if (choice.equals("a")) {
            double annuity = principal * i * Math.pow(1 + i, periods) / (Math.pow(1 + i, periods) - 1);
            System.out.println("Your monthly payment = " + (int) Math.ceil(annuity) + ".");

        } else if (choice.equals("n")) {
        double n = Math.log(payment / (payment - i * principal) / Math.log(1 + i));
        int months = (int) Math.ceil(n);

        int years = months / 12;
        int remMonths = months % 12;

        if (years > 0 && remMonths > 0)
            System.out.println("It will take " + years + " years and " + remMonths + " months to repay this loan.");
        else if  (years > 0)
            System.out.println("It will take " + years + " months to repay this loan.");
        else
            System.out.println("It will take " + remMonths + " months to repay this loan!");

        } else if  (choice.equals("p")) {
            double loan = payment / (i * Math.pow(1 + i, periods) / (Math.pow(1 + i, periods) - 1));
            System.out.println("Your loan principal = " + (int) loan + ".");
        }
    }
}

