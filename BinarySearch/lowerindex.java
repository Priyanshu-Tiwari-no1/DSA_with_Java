public class lowerindex {
        public static int bin_search(int[] arr, int target) {
            int n = arr.length;
            int mid;
            int lo=0,hi=n-1;
            // Binary Search Loop
            while (lo <= hi) {
                mid = (lo + hi) / 2;
                if(target<arr[0]) return mid=1;
                if(target>arr[n-1]) return mid=n;
                if (arr[mid] > target) {
                        hi = mid - 1;  // Narrow down to the left half
                    }
                else if(arr[mid]<target) {
                        lo = mid + 1;  // Narrow down to the right half
                    }
                else {
                        return mid;
                }
            }
            return -1;  // Target not found
        }
    
        public static void main(String[] args) {
            int[] arr = {10,20,30,40,50,60,70,80,90};
            int target = 35;  // Target value to search for
            
            int flag = bin_search(arr, target);
            if (flag == -1) {
                System.out.println("Number not found.");
            } else {
                System.out.println(target + " present at position " + flag);
            }
        }
    }
    

