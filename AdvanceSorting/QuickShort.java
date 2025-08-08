public class QuickShort {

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

    public static void quick_sort(int[] arr, int lo, int hi) {
        if (lo >= hi) return;  // Base case: If the range is invalid, stop recursion
        int idx = partition(arr, lo, hi); // Partition the array
        quick_sort(arr, lo, idx - 1);  // Sort the left part
        quick_sort(arr, idx + 1, hi);  // Sort the right part
    }

    public static void main(String[] args) {
        int[] arr = {4, 9, 7, 1, 2, 3, 6, 8};
        int n = arr.length;
        print(arr);  // Print before sorting
        quick_sort(arr, 0, n - 1);  // Perform quick sort
        print(arr);  // Print after sorting
    }
}