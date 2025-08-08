 class kthSmallestElement{

static int ans=1;
    public static void print(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");  // Changed to print on the same line
        }
        System.out.println();  // To print a new line after the array
    }

    public static void swap(int[] arr, int first, int sec) {
        int temp = arr[first];
        arr[first] = arr[sec];
        arr[sec] = temp;
    }
   //ye mujhe pivot ke left me sare pivot se chote our right me pivot se bade element dega .
    public static int partition(int[] arr, int lo, int hi) {
        int pivot = arr[lo];
        int i = lo + 1;
        int j = hi;

        while (i <= j) {
            // Move i to the right as long as arr[i] <= pivot
            while (i <= hi && arr[i] <= pivot) {
                i++;
            }
            // Move j to the left as long as arr[j] > pivot
            while (arr[j] > pivot && j >= lo + 1) {
                j--;
            }
            // If i and j haven't crossed, swap arr[i] and arr[j]
            if (i < j) {
                swap(arr, i, j);
            }
        }
        swap(arr, lo, j); // Swap pivot with arr[j]
        return j; // Return pivot index
    }

    public static void quick_sort(int[] arr, int lo, int hi,int k) {
        int n=arr.length;
        if (lo > hi) return ;  // Base case: If the range is invalid, stop recursion
        if(lo==hi){
            if(lo==k-1){
                ans=arr[lo];
                return;
            } 
        }
        int idx = partition(arr, lo, hi);
        if(idx==(k-1)){
            ans=arr[idx];
            return;
        }  // Partition the array
        if( k-1 < idx){
            quick_sort(arr, lo, idx - 1,k); 
        }
        else
        quick_sort(arr, idx + 1, hi,k);  // Sort the right part
    }
    public static void main(String[] args) {
        int[] arr = {4, 9, 7, 1, 2, 3, 6, 8};
        int n = arr.length;
        int k=3;
        print(arr);  // Print before sorting
        quick_sort(arr, 0, n - 1,(n-k+1));  // Perform quick sort
        System.out.println(ans); // Print after sorting
    }
}