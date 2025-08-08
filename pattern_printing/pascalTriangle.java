import java.util.Scanner;

public class pascalTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int first = 1;
            
            // Print leading spaces for alignment (center the triangle)
            for (int space = 0; space < n - i - 1; space++) {
                System.out.print(" ");
            }

            // Print the numbers in the current row
            for (int j = 0; j <= i; j++) {
                System.out.print(first + " ");
                // Update 'first' for the next element in the row
                first = first * (i - j) / (j + 1);
            }

            // Move to the next line after printing a row
            System.out.println();
        }
    }
}
