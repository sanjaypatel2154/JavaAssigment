import java.util.Scanner;

public class CurrencyCount {
    public static void main(String[] args) {
        int amount, tens, fives, ones;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the amount to withdraw: ");
        amount = sc.nextInt();

        tens = amount / 10;
        amount = amount % 10;

        fives = amount / 5;
        amount = amount % 5;

        ones = amount; 

        System.out.println("\n--- Currency Notes ---");
        System.out.println("10 Notes: " + tens);
        System.out.println("5 Notes : " + fives);
        System.out.println("1 Notes : " + ones);

    }
}
