import java.util.Scanner;

public class ques06_starGraph {
  /*IF NUMBER OF ROW =4,
   * * * *
   * * 
   * *
   * * * *
   */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number of rows:");
            int n=sc.nextInt();
            for(int i=1;i<=n;i++){
                if(i==1 || i==n){
                for(int j=1;j<=n;j++)
                System.out.print("* ");
                }
                else
              for(int j=1;j<=n/2;j++){
                System.out.print("* ");
               
             }   
            
             System.out.println();
            }
        }
}
