import java.util.Scanner;
public class Divisibleby3or5not15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a positive number");
        int num = sc.nextInt();
        if (num % 5 == 0 || num % 3 == 0) {
            if (num % 15 != 0) {
                System.out.println(+num + " is divisible by 5 or 3 but not 15");
            } else {
                System.out.println("Not matching the required condition ");
            }
        }
        else{
                System.out.println("Not matching the required condition ");
            }
        }
    }


