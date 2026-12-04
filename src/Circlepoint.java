import java.util.Scanner;
public class Circlepoint {
    public static void main(String[] args) {
    int x = 1 , y = 2 , r = 3;
    Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of x1");
        int x1 = sc.nextInt();
        System.out.println("Enter the value of y1");
        int y1 = sc.nextInt();
        double distance = (x-x1)*(x-x1)+(y-y1)*(y-y1);
        System.out.println("The distance between points is " + distance);
        if(distance == r*r){
            System.out.println("The points are at radius ");
        }
        else if(distance > r*r){
            System.out.println("The points are outside the circle");
    }
        else if(distance <r*r){
            System.out.println("The points are inside the circle");
        }
           else{
               System.out.println("The points lie on the other");

        }
        }


}
