public class checkPalindromeArray {
    public static boolean checkPalindromeArray(int[] arr,int n){
        int i=0,j=n-1;
        while(i<=j){
            if(arr[i]!=arr[j]) return false;
            i++;
            j--;
        }
        return true;
    }
    public static void main(String[] args) {
        int[] arr={ 12,13,14,15,14,13,12};
        int n= arr.length;
        if (checkPalindromeArray(arr,n))
            System.out.println("Array is Palindome.");
        else
        System.out.println("Array is not Palindrome.");
    }
}
