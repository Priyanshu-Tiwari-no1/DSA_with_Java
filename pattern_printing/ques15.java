
import java.util.Scanner;
public class ques15 {
/*IF N=4,
  A B C D E F G
  A B C   E F G 
  A B       F G
  A           G
 */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of rows:");
        int n=sc.nextInt();
        for(int i=1;i<=2*n-1;i++){
            System.out.print((char)(i+64)+" ");
        }
        System.out.println();
        n--;

        int nsp=1;
        for(int i=1;i<=n;i++){
            int a=1;
            for(int j=1;j<=n-i+1;j++){
                System.out.print((char)(a+64) +" ");
                a++;
            }
            for(int j=1;j<=nsp;j++){
                System.out.print(" "+ " ");
                a++;
            }
            nsp+=2;
            for(int j=1;j<=n-i+1;j++){
                System.out.print((char)(a+64)+" ");
                a++;
                
            }
            System.out.println();
        }
    }
}
