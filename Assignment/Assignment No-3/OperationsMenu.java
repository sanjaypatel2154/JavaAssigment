import java.util.Scanner;

public class OperationsMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter first number (x): ");
        int x = sc.nextInt();

        System.out.print("Enter second number (y): ");
        int y = sc.nextInt();

        System.out.println("\nOptions:");
        System.out.println("1: Equality Check (x == y)");
        System.out.println("2: Less Than Check (x < y)");
        System.out.println("3: Quotient and Remainder (x / y)");
        System.out.println("4: Range Check (number between x and y)");
        System.out.println("5: Swap values of x and y");
        System.out.print("Enter your choice (1-5): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: 
                if (x == y)
                    System.out.println("x is equal to y");
                else
                    System.out.println("x is not equal to y");
                break;

            case 2: 
                if (x < y)
                    System.out.println("x is less than y");
                else
                    System.out.println("x is not less than y");
                break;

            case 3: 
                if (y != 0) {
                    System.out.println("Quotient: " + (x / y));
                    System.out.println("Remainder: " + (x % y));
                } else {
                    System.out.println("Error: Division by zero not allowed.");
                }
                break;

            case 4: 
                System.out.print("Enter a number to check: ");
                int num = sc.nextInt();
                int min = Math.min(x, y);
                int max = Math.max(x, y);
                if (num >= min && num <= max)
                    System.out.println(num + " lies between " + min + " and " + max);
                else
                    System.out.println(num + " does not lie between " + min + " and " + max);
                break;

            case 5: // Swap
                System.out.println("Before Swap: x = " + x + ", y = " + y);
                int temp = x;
                x = y;
                y = temp;
                System.out.println("After Swap: x = " + x + ", y = " + y);
                break;

            default:
                System.out.println("Invalid choice! Please select 1-5.");
        }

        sc.close();
    }
}
