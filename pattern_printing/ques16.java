import java.util.Scanner;
public class ques16 {
/*IF N=4,
 1 2 3 4 5 6 7
 1 2 3   5 6 7
 1 2       6 7
 1           7
 */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number of rows:");
        int n=sc.nextInt();
        for(int i=1;i<=2*n-1;i++){
            System.out.print((i)+" ");
        }
        System.out.println();
        n--;

        int nsp=1;
        for(int i=1;i<=n;i++){
            int a=1;
            for(int j=1;j<=n-i+1;j++){
                System.out.print((a) +" ");
                a++;
            }
            for(int j=1;j<=nsp;j++){
                System.out.print(" "+ " ");
                a++;
            }
            nsp+=2;
            for(int j=1;j<=n-i+1;j++){
                System.out.print((a)+" ");
                a++;
                
            }
            System.out.println();
        }
    }

}
