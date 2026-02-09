enum Status{
    Run, Fail, Pend, Success;
}

class Enums {
    public static void main(String[] args) {
        Status sc=Status.Run;
        System.out.println(sc);
        System.out.println(sc.ordinal());
        Status[] ss= Status.values();     //form of array
        for(Status s: ss){
           System.out.println(s);
        }
    }
}