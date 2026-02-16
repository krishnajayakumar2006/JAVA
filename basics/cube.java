import java.util.*;
class cubes{
    public void cubenum(int n){
        for(int i=1;i<=n;i++){
            System.out.println("the cube of "+i+" is : "+i*i*i);
        }
    }
}
class cube{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        cubes cu=new cubes();
        System.out.println("enter a limit");
        int num=sc.nextInt();
        cu.cubenum(num);
    }
}