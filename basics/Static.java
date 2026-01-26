//without static keyword
class Mobile{
    String name;
    String brand;
    int price;
    public void show(){
        System.out.println(brand+" : "+name+" : "+price);
    }
}
public class Static{                                      //OUTPUT
    public static void main(String[] args){               //Apple : Smartphone : 150000
        Mobile m1=new Mobile();                           //Samsung : Smartphone : 170000
        m1.brand="Apple";
        m1.price=150000;
        m1.name="Smartphone";
        Mobile m2=new Mobile();
        m2.brand="Samsung";
        m2.price=170000;
        m2.name="Smartphone";
        m1.show();
        m2.show();
    }
}

//making name as static keyword - then the name of both mobile will be changed into one
class Mobile{
    static String name;
    String brand;
    int price;
    public void show(){
        System.out.println(brand+" : "+name+" : "+price);
    }
}
public class Static{                                      //OUTPUT
    public static void main(String[] args){               //Apple : phone : 150000
        Mobile m1=new Mobile();                           //Samsung : phone : 170000
        m1.brand="Apple";
        m1.price=150000;
        Mobile.name="Smartphone";
        Mobile m2=new Mobile();
        m2.brand="Samsung";
        m2.price=170000;
        Mobile.name="phone";
        m1.show();
        m2.show();
    }
}