import java.util.*;
class sum{
    int sum=0;
    public void Sum(int n){
        for (int i=1;i<=n;i++){
            sum=sum+i;
        }
        System.out.println("the sum of the natural numbers is : "+sum);
    }
}
class Naturalnum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        sum s=new sum();
        System.out.println("enter till which sum may taken : ");
        int num=sc.nextInt();
        s.Sum(num);
    }
}