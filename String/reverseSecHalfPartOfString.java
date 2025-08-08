import java.util.Scanner;

public class reverseSecHalfPartOfString {

    public static void swap(int i,int j,StringBuilder str){
       char temp=str.charAt(i);
       str.setCharAt(i,str.charAt(j));
       str.setCharAt(j, temp);
       j=temp;
    }
    public static void reverse(int i,int j,StringBuilder str){
        while(i<=j){
            swap(i,j,str);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String to check Palindrome:");
       StringBuilder str=new StringBuilder(sc.nextLine());
        int n=str.length();
        int i=n/2,j=n-1;
        reverse(i,j,str);
        System.out.println(str);
    }
}