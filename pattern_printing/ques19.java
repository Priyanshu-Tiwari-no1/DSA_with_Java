public class ques19 {
    /*
            1
          2   2
        3       3
      4           4
     */
    public static void main(String[] args){
        for(int i=1;i<=4;i++){
            for(int j=1;j<=2*4-1;j++){
            if(i+j==(4+1) || (i+j)==2*i+(4-1))
               System.out.print(i+" ");
               else
               System.out.print(" "+" ");
            }
            System.out.println();
        }
    }
}
