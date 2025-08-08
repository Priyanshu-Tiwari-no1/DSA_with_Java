import java.util.Scanner;

class stringPalindrome{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String to check Palindrome:");
        String str=sc.nextLine();
        int n=str.length();
        int i=0,j=n-1;
        boolean flag=true;
        str = str.toLowerCase();//must for case sansitive element
        while (i<=j) {
            if(str.charAt(i)!=str.charAt(j))
             flag=false;
             break;
        }
        
        if(flag==false)
            System.out.println("String "+str+" is not palindrome.");
       else
            System.out.println("String "+str+" is palindrome.");
    }
}