//Encapsulation- making the variables as private and initialising getters and setters to access the data
class Human{
    private int age;
    private String name;

    void setAge(int a){
        age=a;
    }
    void setName(String n){
        name=n;
    }

    int getAge(){
        return age;
    }
    String getName(){
        return name;
    }
}
class Encap {
    public static void main(String[] args) {
        Human sc=new Human();
        sc.setAge(10);
        sc.setName("mia");
        System.out.println(sc.getAge());
        System.out.println(sc.getName());
    }
}