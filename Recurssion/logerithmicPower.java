

import java.util.Scanner;

public class logerithmicPower {
    public static int pow2(int b,int p)
    {
        if(p<=0)return 1;
        int ans=pow2(b, p/2);
        if(p%2==0)return ans*ans;
        else return ans*ans*b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the base:");
        int b = sc.nextInt();
        System.out.println("Enter the power:");
        int p = sc.nextInt();
        
        // Call the recursive function and store the result
        int result = pow2(b, p);
        
        // Output the result
        System.out.println(b + " raised to the power " + p + " is " + result);
    }
}
