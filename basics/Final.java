//final keyword for a class, the class cannot be extended
final class Cal{
    public void show(){
        System.out.println("by krishna");
    }
    public void add(int a,int b){
        System.out.println(a+b);
    }
}
class AdvCal extends Cal{       //error occur Cal class cannot be extended

}
public class Final{
    public static void main(String[] args){
        Cal c= new Cal();
        c.show();
        c.add(4,5);
    }
}

//final keyword for a method, class can be extended but method cant be
class Cal{
    public void show(){                //public final void show()
        System.out.println("by krishna");
    }
    public void add(int a,int b){
        System.out.println(a+b);
    }
}
class AdvCal extends Cal{
    public void show(){
        System.out.println("by mia");
    }
}
public class Final{
    public static void main(String[] args){      //output
        AdvCal c= new AdvCal();                  // by mia
        c.show();                                // 9
        c.add(4,5);                        //when final keyword is used mia changes to krishna
    }
}

//final keyword for a variable
class Final {
    public static void main(String[] args) {
        int a =3;                         //9
        a=9;
        final int b=8;
        b=10;               // error occur
        System.out.print(a);
    }
}