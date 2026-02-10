

class function{
    public void playMusic(){
        System.out.println("Music playing");
    }
    public String pen(int num){
        if(num>5){
            return "Pen";
        }else{
            return "No pen";
        }

    }
}


class Methods{
    public static void main(String[] args) {
        function sc=new function();
        sc.playMusic();
        System.out.println(sc.pen(5));
    }
}