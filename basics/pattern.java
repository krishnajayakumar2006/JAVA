//******
//******
//******
//******
public class pattern{
    public static void main(String[] args){
        for(int i=0;i<4;i++){
            for(int j=0;j<5;j++){
                System.out.print(" * "+"");
            }
            System.out.println();
        }
    }
}

//*****
//*   *
//*   *
//*****
public class pattern{
    public static void main(String[] args){
        for(int i=0;i<4;i++){
            if((i==0)||(i==3)){
                for (int j=0;j<5;j++){
                    System.out.print(" * "+"");
                }
            }
            else{
                System.out.print(" *           * ");
            }
            System.out.println();
        }
    }
}

//*
//* *
//* * *
//* * * *
//* * * * *
public class pattern{
    public static void main(String[] args){
        for(int i=1;i<=5;i++){
            for(int j=0;j<i;j++){
                System.out.print(" * "+"");
            }
        System.out.println();
        }
    }
}

