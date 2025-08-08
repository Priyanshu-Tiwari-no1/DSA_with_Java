import java.util.Scanner;
/*
 *******
 *** ***
 **   **
 *     *
 **   **
 *** ***
 *******
 */

public class ques22 {
    public static void main(String[] args){
         Scanner sc=new Scanner(System.in);
        System.out.println("enter number of rows:");
        int n=sc.nextInt();
        //firstline      *
        for(int i=1;i<=2*n-1;i++)
           System.out.print("*"+" ");

        System.out.println();
        n--;



        for(int i=1;i<=n;i++){
            
            for(int j=1;j<=n+1-i;j++)
                System.out.print("*"+" ");
            for(int j=1;j<=2*i-1;j++)
                System.out.print(" "+" ");
            for(int j=1;j<=n+1-i;j++)
                System.out.print("*"+" ");

            System.out.println();
        }

        int nsp=2*n-3;
        for(int i=1;i<=n-1;i++){

            for(int j=1;j<=i+1;j++)
               System.out.print("*"+" ");
            for(int j=nsp;j>=1;j--)
               System.out.print(" "+" ");
             nsp-=2;
            for(int j=1;j<=i+1;j++)
                System.out.print("*"+" ");

            System.out.println();
               }

            System.out.print("*"+" ");
          
            for(int i=1;i<=2*n;i++)
            System.out.print("*"+" ");
 
         System.out.println();
        
        }
        

            }

