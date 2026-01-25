//check if the numbers are equal not

import java.util.*;
public class Equal{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n1=sc.nextInt();
        System.out.println("enter a number");
        int n2=sc.nextInt();
        if (n1==n2){
            System.out.println("equal numbers");
        }
        else{
            System.out.println("not equal numbers");
        }
    }
}