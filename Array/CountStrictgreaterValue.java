import java.util.Arrays;

/*
//this code make T.C O(nlogn) because of array sorting
public class CountStrictgreaterValue {
    public static int countStrictlyGreater(int [] arr,int n,int x){
       Arrays.sort(arr);
       int lo=0,hi=n-1;
       while(hi>=lo){
        int mid=lo+(hi-lo)/2;
        if(arr[mid]<=x) lo=mid+1;
        else hi=mid-1;
       }
       return n-lo;
    }
    public static void main(String[] args) {
        int[] arr = {2, 13, 12, 15, 12, 17,18,38,13,14}; 
        int x=14; // Example input
        int n = arr.length;
        int count= countStrictlyGreater(arr, n,x);  
        System.out.println(count);  // Print the duplicate element
    }
}
*/

public class CountStrictgreaterValue {
    public static int countStrictlyGreater(int[] arr, int n, int x) {
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > x) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = {2, 13, 12, 15, 12, 17, 18, 38, 13, 14};
        int x = 15; 
        int n = arr.length;
        int count = countStrictlyGreater(arr, n, x);
        System.out.println(count);  
    }
}
