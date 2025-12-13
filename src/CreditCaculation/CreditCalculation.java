package CreditCaculation;
import java.util.Scanner;

public class CreditCalculation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the loan principal: ");
        int principal = sc.nextInt();

        System.out.print("""
    What do you want to calculate?
    type "m" - for number of monthly payments,
    type "p" - for monthly payment:""");

        String choice = sc.next();

        if (choice.equals("m")) {
            System.out.print("Enter the monthly payment: ");
            int payment = sc.nextInt();

            int month = (int) Math.ceil((double) principal / payment);
            System.out.println("It will take " + month + " month to repay the loan ");
        } else if (choice.equals("p")) {
            System.out.print("Enter the number of months: ");
            int months = sc.nextInt();

            int payment = (int) Math.ceil((double) principal / months);
            int lastpayment = principal - payment * (months - 1);

            if (payment == lastpayment) {
                System.out.println("Your monthly payment = " + payment);
            } else {
                System.out.println("Your monthly payment = " + payment + " and the last payment = " + lastpayment + ".");
            }
        }
    }
}
