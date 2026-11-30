package BasicsOfJava;
import java.util.Scanner;
public class CalculatingSimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the price : ");
        int p  = sc.nextInt();
        System.out.println("Enter the time : ");
        int t = sc.nextInt();
        System.out.println("Enter the rate : ");
        double r = sc.nextDouble();
        double si = (p*t*r)/100;
        System.out.println("The simple interest is :  " +si);
    }
}
