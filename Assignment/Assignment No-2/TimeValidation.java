import java.util.Scanner;

public class TimeValidation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Hourse : ");
        int hour = sc.nextInt();
        System.out.print("Enter Minuts : ");
        int minut = sc.nextInt();
        System.out.print("Enter Seconds : ");
        int second = sc.nextInt();

        System.out.println("Using Simple if-else");

        if(hour>=0 && hour <=24 && minut >=0 && minut <=60 && second >=0 && second<=60){
            System.out.println("Time is Vailid");
        }else{
            System.out.println("Time is not Vailid");
        }

        System.out.println("Using Nested if-else");
        if(hour>=0 && hour<=24){
            if(minut>=0 && minut<=60){
                if(second>=0 && second<=60){
                    System.out.println("Time is Vailid");
                }else{
                    System.out.println("Second is Invailid");
                }
            }else{
                System.out.println("Minut is Invailid");
            }
        }else{
            System.out.println("Hour is Invailid");
        }
    }
}
