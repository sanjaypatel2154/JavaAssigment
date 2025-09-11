import java.util.Scanner;
public class DigitToWord{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int digit;
        System.out.println("Enter a digit : ");
        digit = sc.nextInt();

        if(digit<0 || digit>9){
            System.out.println("Invailid digit! Please Enter single digit (0-9)");
        }else{
            String word;
            switch (digit) {
                case 0: word = "Zero"; break;
                case 1: word = "One"; break;
                case 2: word = "Two"; break;
                case 3: word = "Three"; break;
                case 4: word = "Four"; break;
                case 5: word = "Five"; break;
                case 6: word = "Six"; break;
                case 7: word = "Seven"; break;
                case 8: word = "Eight"; break;
                case 9: word = "Nine"; break;            
                default: word = "Invailid";
                    break;
            }
            System.out.println("Digit in word : "+word);
        }
        sc.close();
    }
}