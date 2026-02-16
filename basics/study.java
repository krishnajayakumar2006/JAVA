class study{
    float radius;
    double findArea(float radius){

        return 3.14*radius*radius;
    }
    double findPerimeter(float radius){

        return 2*3.14*radius;
    }
}
class Main{
    public static void main(String[] args){
        study s=new study();
        System.out.println(s.findArea(3));
    }
}