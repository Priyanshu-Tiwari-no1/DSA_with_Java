import java.util.Scanner;

public class ques20 {
    /* if n=5 
     1 2 3 4 5 6 7 8 9 indeces
   1           *
   2        *  *  *
   3       *   *   *
   4     *     *     *
   5   * * * * * * * * *
   6     *     *     *
   7       *   *   *
   8         * * *
   9           *
   indices
    */
   
        public static void main(String[] args){
               Scanner sc=new Scanner(System.in);
               System.out.println("enter number of rows:");
                int n=sc.nextInt();          
            for(int i=1;i<=2*n-1;i++){
                for(int j=1;j<=2*n-1;j++){
                    if(i==n || j==n || i+j==n+1 || i+j==2*i+(n-1) || i+j==3*n-1 || i+j==2*j+(n-1))
                    System.out.print("* ");
                    else
                    System.out.print(" "+" ");   
                    
                }
                System.out.println();
            }


    }
}