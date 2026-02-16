import java.util.*;
class finddays{
    public void monthDay(String month){
        if(month.toLowerCase().equals("january") || month.toLowerCase().equals("march") || month.toLowerCase().equals("may") || month.toLowerCase().equals("july") || month.toLowerCase().equals("august") || month.toLowerCase().equals("october") || month.toLowerCase().equals("december")){
            System.out.println("the number of days is : 31");
        }
        else if(month.toLowerCase().equals("april") || month.toLowerCase().equals("june") || month.toLowerCase().equals("september") || month.toLowerCase().equals("november")){
            System.out.println("the number of days is : 30");
        }
        else{
            System.out.println("the number of days is : 28");
        }
    }
}
class Days {
    public static void main(String[] args) {
        finddays day=new finddays();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the month name :");
        String month=sc.nextLine();
        day.monthDay(month);
    }
}