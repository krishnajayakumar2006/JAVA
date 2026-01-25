//check if the number is even or odd

import java.util.*;
public class Evenodd {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        if (n%2==0){
            System.out.println("it is an even number");
        }
        else{
            System.out.println("it is an odd number");
        }
    }
}
