//enter 2 numbers and do sum,diff,product,division according to users interest and return the result

import java.util.*;
public class Switch{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n1=sc.nextInt();
        System.out.println("enter a number");
        int n2=sc.nextInt();
        System.out.println("enter 1/2/3/4(1.Add 2.Diff 3.product 4.division)");
        int charnum=sc.nextInt();
        switch(charnum){
            case 1: System.out.println("sum:"+(n1+n2));
            break;
            case 2: System.out.println("diff:"+(n1-n2));
            break;
            case 3: System.out.println("product:"+(n1*n2));
            break;
            case 4: System.out.println("division:"+(n1/n2));
            break;
        }
    }
}