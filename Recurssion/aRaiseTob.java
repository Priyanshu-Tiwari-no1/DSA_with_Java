package Recurssion;
import java.util.Scanner;
public class aRaiseTob {
    public static int pow1(int b, int p) {
        // Base case: when power is 0, return 1
        if (p == 0) {
            return 1;
        }
        // Recursive case: b^p = b * b^(p-1)
        return b * pow1(b, p - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base:");
        int b = sc.nextInt();
        System.out.println("Enter the power:");
        int p = sc.nextInt();       
        // Call the recursive function and store the result
        int result = pow1(b, p);
        // Output the result
        System.out.println(b + " raised to the power " + p + " is " + result);
    }
}
