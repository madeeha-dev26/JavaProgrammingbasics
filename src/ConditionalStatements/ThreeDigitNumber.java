package ConditionalStatements;
import java.util.Scanner;
public class ThreeDigitNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        if(num>99 && num<=999){
            System.out.println("Entered number is three digit number");
        }
        else{
            System.out.println("Entered number is not three digit number");
        }
    }
}
