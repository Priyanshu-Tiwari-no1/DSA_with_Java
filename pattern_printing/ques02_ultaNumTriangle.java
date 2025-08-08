import java.util.Scanner;
public class ques02_ultaNumTriangle {
    public static void main(String[] args){
      /*
        1 2 3 4
        1 2 3
        1 2
        1
       */
            for(int i=1;i<=4;i++){
                for(int j=1;j<=4-i+1;j++){
                    System.out.print(j+" ");
                }
                System.out.println();
            }
        }
}
