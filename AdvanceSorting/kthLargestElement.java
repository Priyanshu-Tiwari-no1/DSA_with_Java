 class kthLargestElement {
    static int ans;

     public static void print(int [] arr)
    {
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void swap(int[] arr,int lo,int hi)
    {
        int temp=arr[lo];
        arr[lo]=arr[hi];
        arr[hi]=temp;
    }

public static int partition(int[] arr, int lo, int hi) {
    int pivot = arr[lo], pivotidx = lo;
    int smallfrompivot = 0;
    //Count elements smaller than or equal to pivot
    for (int i = lo + 1; i <= hi; i++) {
        if (arr[i] <= pivot) smallfrompivot++;
    }
    int correctidx = pivotidx + smallfrompivot;
    swap(arr, pivotidx, correctidx); // Place pivot at correct index

    //Partition logic
    int i = lo, j = hi;
    while (i < correctidx && j > correctidx) {
        if (arr[i] <= pivot) i++;
        else if (arr[j] > pivot) j--;
        else {
            swap(arr, i, j);
        }
    }
    return correctidx;
}


   public static void quickSort(int[] arr,int lo,int hi,int k)
    {   int n=arr.length;
      if (lo > hi) return ;  // Base case: If the range is invalid, stop recursion
        // if(lo==hi){
        //     if(lo==k-1){
        //         ans=arr[lo];
        //         return;
        //     } 
        // }
        int idx = partition(arr, lo, hi);
        if(idx==k-1){
            ans=arr[idx];
            return;
        }  // Partition the array
        if( k-1 < idx){
            quickSort(arr, lo, idx - 1,k); 
        }
        else
        quickSort(arr, idx + 1, hi,k);  // Sort the right part
    
    }
    public static void main(String[] args) {
        int[] arr={4,6,7,1,9,8,2,3,5};
        int n=arr.length;
        int k=3;
        ans=-1;
        print(arr);
        quickSort(arr,0,n-1,k);
        System.out.println(ans);
    }
    

}