package Loops;
import java.util.Scanner;
public class GreatestofFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        int hf = 1;
        int Shf = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                Shf = hf;
                hf = i;

            }
        }
        System.out.println("Greatest Factor : " + hf);
        System.out.println("Second Factor :" + Shf);


    }
}




