public class IsArraySortedOrNot {
    public static boolean checkSorted(int[] arr,int n){
        if(n == 1) return true;
        for(int i=1;i<n;i++){
            if(arr[i]<arr[i-1])
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr = {2, 13, 14, 15, 17,18,38}; 
        int n = arr.length;
        if(checkSorted(arr, n))
        System.out.println("Array is  sorted.");
        else
        System.out.println("array is  not sorted.");
    }
}
