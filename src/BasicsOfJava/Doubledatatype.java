package BasicsOfJava;

public class Doubledatatype {
    public static void main(String[] args) {
        double x = 5;
        double y = 2;
        //double z = x/y;//2.5
       double z = 5/2;//2.0    In this case the computer thinks that 5 and 2 are integers so the answer
        // must be integer and then sees the data type of z and converts into double with .0
//        float f = x*y;
        System.out.println(z);
//        System.out.println(f);
    }
}
