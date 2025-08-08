import java.util.Arrays;
public class uniquenumber {
public static int find_unique(int[] arr,int n)
{
    for(int i=1;i<n-1;i++)
    {
        if(arr[i]!=arr[i-1] && arr[i]!=arr[i+1])
        return arr[i]; 
    }
    return -1;
}
    public static void main(String [] args){
    int[] arr={10,20,30,10,20,40,23,30,40};
    int n=arr.length;
     Arrays.sort(arr);
    for(int ele:arr) System.out.print(ele+" ");
    int flag= find_unique(arr, n);
    if (flag==-1)
     {
        System.out.println("no value are unique.");
      }
    else{
        System.out.println(flag+" is a unique value in array.");
      }   
        }
 }
    

