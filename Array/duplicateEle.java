// import java.util.Arrays;
// import java.util.Scanner;

// public class duplicateEle {
//     public static int duplicate(int[] arr,int n){
//         Arrays.sort(arr);
//         for(int i=1;i<n;i++){
//             if(arr[i]==arr[i-1]) return arr[i];
//         }
//         return -1;
//     }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("enter the size of array:");
//         int n=sc.nextInt();
//         System.out.println("enter the values to array:");
//         int[] arr=new int[n];
//         for(int i=0;i<n;i++){
//             arr[i]=sc.nextInt();
//         }
//         int dup = duplicate(arr, n);  // Find duplicate
//         System.out.println(dup);  // Print the duplicate element
//      }
 //}
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class duplicateEle {
    
    // Method to find duplicates in the array
    public static List<Integer> duplicate(int[] arr, int n) {
        Arrays.sort(arr);  // Sort the array
        List<Integer> ans = new ArrayList<>();  // List to store duplicates
        
        for (int i = 1; i < n; i++) {
            if (arr[i] == arr[i - 1]) {
                // Check if the duplicate is already added
                if (ans.isEmpty() || ans.get(ans.size() - 1) != arr[i]) {
                    ans.add(arr[i]);
                }
            }
        }
        return ans;  // Return list of duplicates
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Read input size and array values
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        
        System.out.println("Enter the values to array:");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        // Call duplicate function to find duplicates
        List<Integer> dup = duplicate(arr, n);
        
        // Print the duplicate elements
        if (dup.isEmpty()) {
            System.out.println("No duplicate elements found.");
        } else {
            System.out.print("The duplicate elements are: ");
            for (int num : dup) {
                System.out.print(num + " ");
            }
        }
    }
}
