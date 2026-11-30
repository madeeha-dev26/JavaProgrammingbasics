package BasicsOfJava;
import java.util.Scanner;
public class AreaofCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle : ");
        int r = sc.nextInt();
        System.out.println("The radius is : " + r);
        double pi = 3.14;
        double area = pi*r*r;
        System.out.println("Area of the circle is : " + area);
    }
}
