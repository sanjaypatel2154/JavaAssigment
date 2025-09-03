import java.util.Scanner;

public class CaseChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);


        if (ch >= 'a' && ch <= 'z') {
            ch = (char)(ch - 32); 
        } else if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32); 
        }

        System.out.println("Converted Character: " + ch);

        sc.close();
    }
}
