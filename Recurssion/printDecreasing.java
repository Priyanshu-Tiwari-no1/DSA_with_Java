package Recurssion;
import java.util.Scanner;
public class printDecreasing {
    static int n;
    public static void print(int n)
    {
        if(n<1)return;
        System.out.println(n);
        print(n-1);
        //System.out.println(n);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter top point:");
        n=sc.nextInt();
        print(n);
    }
}
