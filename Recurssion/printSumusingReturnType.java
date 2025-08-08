package Recurssion;

import java.util.Scanner;

public class printSumusingReturnType {
    public static int sum(int n)
    {
       if(n==1|| n==0)return n;
       return n+sum(n-1);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter uptill you want to sum :");
        int n=sc.nextInt();
        int ans=sum(n);
        System.out.println(ans+" is the answer..");
    }
}
