public class ques17 {
    /*
    *           *
      *       *
        *   *
          * 
     */
    public static void main(String[] args){
        for(int i=1;i<=4;i++){
            for(int j=1;j<=2*4-1;j++){
            if(i==j || i+j==2*4)
            System.out.print("* ");
            else
            System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}
