package ConditionalStatements;
import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;
public class Greatestofthree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number :");
        int num2 = sc.nextInt();
        System.out.println("Enter third number : ");
        int num3 = sc.nextInt();
        if(num1>num2 && num1>num3){
            System.out.println("First number that is "+num1+ " is greater than " +num2+ " and " +num3);
        }
        else if(num2>num1 && num2>num3){
            System.out.println("Second number that is  "+num2+ " is greater than " +num1+ " and " +num3);
        }
        else{
            System.out.println("Third number that is "+num3+ " is greater than " +num2+ " and " +num1);
        }
    }
}
