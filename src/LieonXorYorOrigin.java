import java.util.Scanner;
public class LieonXorYorOrigin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter X coordinate");
        int x = sc.nextInt();
        System.out.println("Enter Y coordinate");
        int y = sc.nextInt();
        if (x == 0 && y == 0) {
            System.out.println(" point lies on origin");
        }
           else if (x == 0) {
                System.out.println("point lies on y-axis");
            } else if(y==0){
                System.out.println("point lies on x-axis");
            }
           else{
            System.out.println("The point neither lies in x or y-axis");
        }
        }
    }

