import java.util.Scanner;

public class merge_sortedArray {
    static void merge(int[] a ,int[] b,int[] c,int n1,int n2)
     {
        int i=0,j=0,k=0;
          while (i<n1 && j<n2)
         {
            if(a[i]<b[j])
            c[k++]=a[i++];
            else
            c[k++]=b[j++];
         }
         for(int p=0;p<(n1+n2);p++)
         {
            while(i<n1){
                c[k++]=a[i++];
            }
            while(j<n2){
                c[k++]=a[j++];
            }
        }
          }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of 1st array:");
        int n1=sc.nextInt();
        System.out.println("enter the size of 2nd array:");
        int n2=sc.nextInt();
        System.out.println("enter the values to 1st array:");
        int[] a=new int[n1];
        for(int i=0;i<n1;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("enter the values to 2nd array:");
        int[] b=new int[n2];
        for(int i=0;i<n2;i++){
            b[i]=sc.nextInt();
        }
        int[] c=new int[n1+n2];
        merge(a,b,c,n1,n2);
        System.out.println("Merged sorted array is:");
        for(int i=0;i<n1+n2;i++){
            System.out.println(c[i]+" ");
        }
    }
}
