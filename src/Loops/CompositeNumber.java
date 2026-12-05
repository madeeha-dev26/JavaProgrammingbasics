package Loops;
import java.util.Scanner;
public class CompositeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();
        for(int i = 2 ;i<n ; i++){
            if(n%i==0){
                System.out.println("Composite number");
                break;
            }
        }
    }
}
