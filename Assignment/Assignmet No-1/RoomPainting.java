import java.util.Scanner;

public class RoomPainting {
    public static void main(String[] args) {
        double length, breadth, height;
        double doorLength, doorHeight, windowLength, windowHeight;
        double wallArea, doorArea, windowArea, paintArea, roofArea;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room length: ");
        length = sc.nextDouble();

        System.out.print("Enter room breadth: ");
        breadth = sc.nextDouble();

        System.out.print("Enter room height: ");
        height = sc.nextDouble();

        System.out.print("Enter door length: ");
        doorLength = sc.nextDouble();

        System.out.print("Enter door height: ");
        doorHeight = sc.nextDouble();

        System.out.print("Enter window length: ");
        windowLength = sc.nextDouble();

        System.out.print("Enter window height: ");
        windowHeight = sc.nextDouble();

        wallArea = 2 * (length * height) + 2 * (breadth * height);
        doorArea = doorLength * doorHeight;
        windowArea = windowLength * windowHeight;

        paintArea = wallArea - (doorArea + 2 * windowArea);
        roofArea = length * breadth;

        System.out.println("Area to be Painted (Walls): " + paintArea);
        System.out.println("Area to be Whitewashed (Roof): " + roofArea);
    }
}
