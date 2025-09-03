import java.util.Scanner;

public class SalesDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double totalAmount = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter quantity for item " + i + ": ");
            int qty = sc.nextInt();

            System.out.print("Enter rate for item " + i + ": ");
            double rate = sc.nextDouble();

            totalAmount += qty * rate;
        }

        System.out.println("\nTotal Sales Amount = " + totalAmount);

        double discount = 0;
        if (totalAmount > 5000) {
            discount = totalAmount * 0.20;
        } else if (totalAmount >= 3000) {
            discount = totalAmount * 0.15;
        } else if (totalAmount >= 1000) {
            discount = totalAmount * 0.08;
        }

        double netAmount = totalAmount - discount;

        System.out.println("Discount = " + discount);
        System.out.println("Net Amount Payable = " + netAmount);

        sc.close();
    }
}
