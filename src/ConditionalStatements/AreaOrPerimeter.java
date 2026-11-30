package ConditionalStatements;
import java.util.Scanner;
public class AreaOrPerimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length");
        int l = sc.nextInt();
        System.out.println("Enter the breadth");
        int b = sc.nextInt();
        double area = l*b;
double perimeter = 2*(l+b);
System.out.println("Area is : " +area);
System.out.println("Perimeter is : " +perimeter);
        if(area>perimeter){
            System.out.println("Area is greater than perimeter");
        }
        else{
            System.out.println("Perimeter is greater than area");
}
}
}