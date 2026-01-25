import java.util.Scanner;
public class Radius {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the radius");
        int r=sc.nextInt();
        double a=3.14*r*r;
        System.out.println("the area of the circle is"+a);
    }
}