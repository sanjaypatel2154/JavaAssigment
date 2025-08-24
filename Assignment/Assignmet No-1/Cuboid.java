import java.util.Scanner;

public class Cuboid {
    public static void main(String[] args) {
        double l, b, h, surfaceArea, volume;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        b = sc.nextDouble();

        System.out.print("Enter height: ");
        h = sc.nextDouble();

        surfaceArea = 2 * (l * b + l * h + b * h);
        volume = l * b * h;

        System.out.println("Surface Area of Cuboid: " + surfaceArea);
        System.out.println("Volume of Cuboid: " + volume);
    }
}
