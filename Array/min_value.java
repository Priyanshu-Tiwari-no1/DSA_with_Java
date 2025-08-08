 import java.util.Scanner;

    public class min_value {
    public static int minele(int[] arr,int n){
       int min=Integer.MAX_VALUE;
       for(int i=0;i<n;i++){
       min=Math.min(min,arr[i]);
       }
       return min;
    }
    public static void main(String [] ar){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the array size:");
        int n=sc.nextInt();
        System.out.println("enter the array elements:");
        int [] arr=new int[n];
        for(int i=0;i<n;i++)
        {arr[i]=sc.nextInt();}
        int mine=minele(arr,n);
        System.out.println(mine);
        }
}
