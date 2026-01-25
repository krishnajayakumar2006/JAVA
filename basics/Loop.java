//print numbers from 0 to n
import java.util.*;
public class Loop{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n =sc.nextInt();
        for (int i=0;i<=n;i++){
            System.out.println(i);
        }
    }
}

//sum of first n natural numbers
//import java.util.*;
//public class Loop{
//    public static void main(String[] args){
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter a number");
//        int n=sc.nextInt();
//        int sum=0;
//        while(n!=0){
//             sum=sum+n;
//             n=n-1;
//        }
//        System.out.println("the sum of the elements is"+sum);
//    }
//}

//print even numbers till n
//import java.util.*;
//public class Loop {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter a number");
//        int n=sc.nextInt();
//        for(int i=0;i<=n;i++){
//            if(i%2==0){
//                System.out.println(i);
//            }
//        }
//    }
//}

//print all natural numbers in reverse order
//import java.util.*;
//public class Loop {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter a number");
//        int n=sc.nextInt();
//        for(int i=n;i>=0;i--){
//            System.out.println(i);
//        }
//    }
//}

//print a multiplication table
//import java.util.*;
//public class Loop {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter a number");
//        int n=sc.nextInt();
//        for(int i=1;i<=10;i++) {
//            int pro = i * n;
//            System.out.println(i + "x" + n + "=" + pro);
//        }
//    }
//}

//find the factorial value
//import java.util.*;
//public class Loop {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter a number");
//        int n = sc.nextInt();
//        int fac=1;
//        for(int i=1;i<=n;i++){
//            fac=fac*i;
//        }
//        System.out.println("the factorial of the number is "+fac);
//    }
//}

//
//import java.util.*;
//public class Loop {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter a number");
//        int n = sc.nextInt();
//        int rev=0;
//        while(n!=0){
//            rev=rev*10+n%10;
//            n=n/10;
//        }
//        System.out.println(rev);
//    }
//}


