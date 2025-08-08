public class diffOfSumEvenAndOddindices {
    public static int  difference (int[] arr,int n){
        int evenSum=0,oddSum=0;
    for(int i=0;i<n;i++){
        if(i % 2 == 0)
        evenSum += arr[i];
        else
        oddSum += arr[i];
    }
    int diff=evenSum-oddSum;
    return (diff >= 0) ? diff : -diff; 
    }
        public static void main(String[] args) {
            int[] arr = {2, 13, 12, 15, 12, 17,18,38,13,14}; 
            int n = arr.length;
           int diff=difference(arr,n);
           System.out.println(diff);
    }
}
