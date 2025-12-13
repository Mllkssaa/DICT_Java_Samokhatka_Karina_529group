package CreditCaculation;

public class CreditCalculation {
    public static void main(String[] args) {

        if (args.length < 4) {
            System.out.println("Incorrect parameters");
            return;
        }

        String type = args[0];         // Тип платежу: diff або annuity
        String principalStr = args[1]; // Сума кредиту
        String periodsStr = args[2];   // Кількість місяців
        String interestStr = args[3];  // Річна ставка %

        try {
            double principal = Double.parseDouble(principalStr);
            int periods = Integer.parseInt(periodsStr);
            double interest = Double.parseDouble(interestStr);

            if (principal < 0 || periods < 0 || interest < 0) {
                System.out.println("Incorrect parameters");
                return;
            }

            double i = interest / (12 * 100); // Місячна ставка

            if (type.equalsIgnoreCase("diff")) {
                double total = 0;
                for (int m = 1; m <= periods; m++) {
                    double payment = principal / periods +
                            i * (principal - principal * (m - 1) / periods);
                    int rounded = (int) Math.ceil(payment);
                    total += rounded;
                    System.out.println("Month " + m + ": payment is " + rounded);
                }
                System.out.println("Overpayment = " + (int) (total - principal));

            } else if (type.equalsIgnoreCase("annuity")) {
                double annuityPayment = principal * i * Math.pow(1 + i, periods) /
                        (Math.pow(1 + i, periods) - 1);
                int rounded = (int) Math.ceil(annuityPayment);
                System.out.println("Annuity payment = " + rounded);
                System.out.println("Overpayment = " + (int) (rounded * periods - principal));
            } else {
                System.out.println("Incorrect parameters");
            }

        } catch (NumberFormatException e) {
            System.out.println("Incorrect parameters");
        }
    }
}

