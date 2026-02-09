class Buffer {
    static void main(String[] args) {
        StringBuffer sc=new StringBuffer("navin");
        sc.append(" reddy");
        System.out.println(sc);
        System.out.println(sc.capacity());
        System.out.println(sc.insert(6,"java "));
    }
}