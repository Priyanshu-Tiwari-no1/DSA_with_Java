import java.util.Scanner;

public class Leap_year {
    public static boolean find_leapyear(int n){
        if(n%4==0) return true;
        else return false;
    }
    public static void main(String[] args){
       Scanner scan=new Scanner(System.in);
        System.out.println("Enter the year:");
        int n =scan.nextInt();
        if(find_leapyear(n))
            System.out.println("Leap Year");
        else
            System.out.println("Not Leap Year");
        }
}
