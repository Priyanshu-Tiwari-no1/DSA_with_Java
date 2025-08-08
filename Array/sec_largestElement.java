import java.util.Scanner;

public class sec_largestElement {
    public static int secMax(int[] arr,int n){
       int max=Integer.MIN_VALUE;
       for(int i=0;i<n;i++){
       max=Math.max(max,arr[i]);
       }
       int smax=Integer.MIN_VALUE;
       for(int i=0;i<n;i++){
        if(arr[i]>smax && arr[i]<max)
        {
            smax=Math.max(smax,arr[i]);
        }
      
       }
       return smax;
    }
    public static void main(String [] ar){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the array size:");
        int n=sc.nextInt();
        System.out.println("enter the array elements:");
        int [] arr=new int[n];
        for(int i=0;i<n;i++)
        {arr[i]=sc.nextInt();}
        int sec_max=secMax(arr,n);
        System.out.println(sec_max);
        }
}
