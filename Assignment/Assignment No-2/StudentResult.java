import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks for Subject 1: ");
        float m1 = sc.nextFloat();

        System.out.print("Enter marks for Subject 2: ");
        float m2 = sc.nextFloat();

        System.out.print("Enter marks for Subject 3: ");
        float m3 = sc.nextFloat();

        float total = m1 + m2 + m3;
        float average = total / 3;

        System.out.println("Total Marks = " + total);
        System.out.println("Average Marks = " + average);

    
        if (average >= 60) {
            System.out.println(" First Class");
        } else if (average >= 50) {
            System.out.println(" Second Class");
        } else if (average >= 35) {
            System.out.println(" Pass Class");
        } else {
            System.out.println(" Fail");
        }

        sc.close();
    }
}
