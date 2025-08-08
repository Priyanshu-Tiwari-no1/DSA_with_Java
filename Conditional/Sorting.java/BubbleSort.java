
public class BubbleSort {

    public static void print(int [] arr)
    {
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public static void main(String[] args) {
        int[] arr={10,-4,8,5,1,4,3,7};
        int n=arr.length;
        print(arr);
        boolean flag=true;
        for(int i=0;i<n-1;i++)
        {
             for(int j=0;j<n-1;j++)
             {
               if(arr[j]>arr[j+1])
                 {
                   swap(arr,j,j+1);
                   flag=false;
                 }
            }
            if(flag==true) break;
        }
        print(arr);
    }
}
