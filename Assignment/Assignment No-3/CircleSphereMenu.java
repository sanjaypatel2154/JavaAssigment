import java.util.Scanner;

public class CircleSphereMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept radius
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();

        // Menu
        System.out.println("\nMenu:");
        System.out.println("1: Area of Circle");
        System.out.println("2: Circumference of Circle");
        System.out.println("3: Volume of Sphere");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                double area = Math.PI * radius * radius;
                System.out.println("Area of Circle = " + area);
                break;

            case 2:
                double circumference = 2 * Math.PI * radius;
                System.out.println("Circumference of Circle = " + circumference);
                break;

            case 3:
                double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
                System.out.println("Volume of Sphere = " + volume);
                break;

            default:
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
        }

        sc.close();
    }
}
