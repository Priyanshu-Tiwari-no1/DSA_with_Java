public class normalBinarySearch {
    public static int bin_search(int[] arr, int target) {
        int n = arr.length;
        int mid;
        int lo = 0, hi = n - 1;
        
        // Binary Search Loop
        while (lo <= hi) {
            mid = (lo + hi) / 2;
            if (arr[mid] == target) {
                return mid;  // Target found, return its index
            } else {
                if (arr[mid] > target) {
                    hi = mid - 1;  // Narrow down to the left half
                } else {
                    lo = mid + 1;  // Narrow down to the right half
                }
            }
        }
        return -1;  // Target not found
    }

    public static void main(String[] args) {
        int[] arr = {12, 14, 15, 17, 25, 37, 59, 67, 78};
        int target = 7;  // Target value to search for
        
        int flag = bin_search(arr, target);
        if (flag == -1) {
            System.out.println("Number not found.");
        } else {
            System.out.println(target + " present at position " + flag);
        }
    }
}
