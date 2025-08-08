import java.util.Scanner;
public class profit_loss {
public static void    find_profit_loss(int CP,int SP){
    if(CP>SP)
    System.out.println("Loss");
    else
    System.out.println("Profit");
}

       public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the cost price:");
        int CP=scan.nextInt();
        System.out.println("Enter the selling price:");
        int SP=scan.nextInt();
        find_profit_loss(CP,SP);

    }
}
