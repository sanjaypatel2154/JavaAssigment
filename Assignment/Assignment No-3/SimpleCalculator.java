import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first num : ");
        int num1 = sc.nextInt();
        System.out.print("Enter Second num : ");
        int num2 = sc.nextInt();
        System.out.print("Enter any operatior (+,-,*,/) : ");
        char op = sc.next().charAt(0);

        int result;

        switch (op) {
            case '+':
                result = num1 + num2;
                System.out.println(result);
             break;
             case '-':
                result = num1 - num2;
                System.out.println(result);
                break;
             case '*':
                result = num1 * num2;
                System.out.println(result);
                break;
             case '/' : 
                if(num2 !=0){
                    result = num1/num2;
                    System.out.println(result);   
                }  else{
                    System.out.println("Error : Division by Zero is Not allowed");
                }
        
            default:
                System.out.println("Please Enter Vailid Operator");

                break;
        }
        sc.close();
    }
}
