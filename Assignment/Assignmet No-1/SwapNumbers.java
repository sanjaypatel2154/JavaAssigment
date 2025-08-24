import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        int a, b, temp;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.println("\n--- Using Temporary Variable ---");
        temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping: a = " + a + ", b = " + b);

        System.out.print("\nEnter first number again: ");
        a = sc.nextInt();
        System.out.print("Enter second number again: ");
        b = sc.nextInt();

        System.out.println("\n--- Using + and - ---");
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After swapping: a = " + a + ", b = " + b);

        System.out.print("\nEnter first number again: ");
        a = sc.nextInt();
        System.out.print("Enter second number again: ");
        b = sc.nextInt();

        System.out.println("\n--- Using * and / ---");
        a = a * b;
        b = a / b;
        a = a / b;
        System.out.println("After swapping: a = " + a + ", b = " + b);

    }
}
