package BasicsOfJava;
import java.util.Scanner;
public class SumOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a and b : ");
         int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("The value of a and b is : " +a+ " "+b);
        int sum = a+b;
        System.out.println("Sum of "+a+" and "+b+" is : " +sum);
        sc.close();

    }
}
