import java.util.Scanner;

public class ques18 {
   /*
         *
       *   * 
     *       *
   *           *
     *       *
       *   *
         *    
 */
        public static void main(String[] args){
          //1st method
          /* 
           for(int i=1;i<=4-1;i++){
                for(int j=1;j<2*4-1;j++){
                    if(i+j==4+1 || i+j==2*i+(4-1))
                    System.out.print("* ");
                else
                System.out.print(" "+" ");   
                    
                }
                System.out.println();
            }


            for(int i=1;i<=4;i++){
                for(int j=1;j<=2*4-1;j++){
                if(i==j || i+j==2*4)
                System.out.print("* ");
                else
                System.out.print(" "+" ");
                }
                */

            //2nd method
            Scanner sc=new Scanner(System.in);
               System.out.println("enter number of rows:");
                int n=sc.nextInt(); 
                for(int i=1;i<=2*n-1;i++){
                    for(int j=1;j<=2*n-1;j++){
                        if( i+j==n+1 || i+j==2*i+(n-1) || i+j==3*n-1 || i+j==2*j+(n-1))
                        System.out.print("* ");
                        else
                        System.out.print(" "+" ");   
                        
                    }
                System.out.println();
            }
        }  }                                     