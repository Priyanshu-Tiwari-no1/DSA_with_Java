import java.util.Scanner;
public class type_of_triangle {
    public static void find_triangle(int a ,int b,int c){
    if(a==b && b==c)
        System.out.println("Equilateral Triangle");
    else if((a==b || b==c || c==a) && (a!=b || b!=c || c!=a))
       System.out.println(b+" Isoscalene Triangle");
    else
       System.out.println(c+"Scalene Triangle ");
    }
       public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter three sides of triangle:");
        int a=scan.nextInt();
        int b=scan.nextInt();
        int c=scan.nextInt();
        find_triangle(a,b,c);
        }
}
