import java.util.*;
class greatnum{
    public void great(int n1, int n2, int n3){
        if (n1>n2 && n1>n3){
            System.out.println("the greatest num is : "+n1);
        }
        else if(n2>n1 && n2>n3){
            System.out.println("the greatest num is : "+n2);
        }
        else{
            System.out.println("the greatest num is : "+n3);
        }
    }
}

class greatest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        greatnum gn=new greatnum();
        System.out.println("enter a number");
        int n1=sc.nextInt();
        System.out.println("enter a number");
        int n2=sc.nextInt();
        System.out.println("enter a number");
        int n3=sc.nextInt();
        gn.great(n1,n2,n3);
    }
}