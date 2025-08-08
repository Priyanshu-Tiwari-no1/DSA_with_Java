import java.util.Scanner;

public class ques03_UpperAlphaTriangle {
    /* if =4,
     A
     A B
     A B C
     A B C D
     */
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter number of rows:");
            int n=sc.nextInt();
            for(int i=1;i<=n;i++){
                for(int j=1;j<=i;j++){
                    System.out.print((char)(j+64)+" ");
                }
                System.out.println();
            }
        }

}
