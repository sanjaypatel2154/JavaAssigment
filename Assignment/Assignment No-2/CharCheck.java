import java.util.Scanner;

public class CharCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

      
        if (ch >= 48 && ch <= 57) {
            System.out.println("It is a Digit.");
        } else if (ch >= 97 && ch <= 122) {
            System.out.println("It is a Lowercase Alphabet.");
        } else if (ch >= 65 && ch <= 90) {
            System.out.println("It is an Uppercase Alphabet.");
        } else {
            System.out.println("It is not a Digit or Alphabet.");
        }

        sc.close();
    }
}
