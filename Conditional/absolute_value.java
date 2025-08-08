import java.util.Scanner;

public class absolute_value {
    public static int find_absolute(int n){
      if(n<0) return n*(-1);
      else    return n;
     
     
    }
     public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n =scan.nextInt();
        int x=  find_absolute(n);
       System.out.println("Absolute value is :"+x);


    }
}
