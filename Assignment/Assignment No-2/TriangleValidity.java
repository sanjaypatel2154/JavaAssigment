import java.util.Scanner;
public class TriangleValidity {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first side : ");
        int a = sc.nextInt();

        System.out.print("Enter Second side : ");
        int b = sc.nextInt();

        System.out.print("Enter Third side : ");
        int c = sc.nextInt();

        if((a+b>c) && (b+c>a) && (c+b>a)){
            System.out.println("Triangle is Vailid");
        }else{
            System.out.println("Triangle is not vailid");
        }
    }
}
