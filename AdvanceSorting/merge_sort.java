class countInversionProblem {
    
    // Function to print the array
    public static void print(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");  // Changed to print on the same line
        }
        System.out.println();  // To print a new line after the array
    }

    // Function to merge two sorted arrays
    public static void mergesortedarr(int[] a, int[] b, int[] c) {
        int i = 0, j = 0, k = 0;
        // Merge the two arrays into c
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                c[k++] = a[i++];
            } 
            else {
                c[k++] = b[j++];
            }
        }
        // If any elements left in a
        while (i < a.length) {
            c[k++] = a[i++];
        }
        // If any elements left in b
        while (j < b.length) {
            c[k++] = b[j++];
        }
    }

    // Function to perform merge sort
    public static void mergedsort(int[] arr) {
        int n = arr.length;
        if (n < 2) return; // Base case: if array is of size 1 or 0, no need to sort
        
        // Split the array into two halves
        int mid = n / 2;
        int[] a = new int[mid];
        int[] b = new int[n - mid];
        
        for (int i = 0; i < mid; i++) {
            a[i] = arr[i];
        }
        for (int i = mid; i < n; i++) {
            b[i - mid] = arr[i];
        }

        // Recursively sort both halves
        mergedsort(a);
        mergedsort(b);
        
        // Merge the sorted halves into arr
        mergesortedarr(a, b, arr);
    }

    public static void main(String[] args) {
        int[] arr = {2, 13, 12, 15, 12, 17};
        print(arr);  // Print before sorting
        mergedsort(arr);  // Perform merge sort
        print(arr);  // Print after sorting
    }      
}
