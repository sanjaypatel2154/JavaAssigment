import java.util.Scanner;

public class LibraryFine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept number of days late
        System.out.print("Enter number of days late: ");
        int days = sc.nextInt();

        int finePerDay;
        
        // Fine calculation rules
        if (days < 5) {
            finePerDay = 2;
        } else if (days <= 10) {
            finePerDay = 3;
        } else {
            finePerDay = 5;
        }

        int totalFine = days * finePerDay;

        System.out.println("Total Fine = Rs. " + totalFine);

        sc.close();
    }
}
