//Return the name entered by the user
import java.util.*;
public class Function {
    public static void printName(String name){
        System.out.println(name);
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a name");
        String n=sc.nextLine();
        printName(n);
    }
}