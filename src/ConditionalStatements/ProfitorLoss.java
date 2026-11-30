package ConditionalStatements;
import java.util.Scanner;
public class ProfitorLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the cost price");
        int cp = sc.nextInt();
        System.out.println("Enter the selling price");
        int sp = sc.nextInt();
        double profit = sp-cp;
        if(sp>cp){
            System.out.println("Profit is occured");
            System.out.println("The profit is : "+profit);
        }
        else{
            System.out.println("Loss is occured");
        }
    }
}
