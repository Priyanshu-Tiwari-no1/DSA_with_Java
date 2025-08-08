import java.sql.Array;
import java.util.ArrayList;

public class subsetOfString {
    static ArrayList<String>arr=new ArrayList<>();
    public static void print_subset(int i,String s,String ans){
        if(i==s.length()){
            arr.add(ans);
            return;
        }
        print_subset(i+1,s,ans);
        char ch=s.charAt(i);
        print_subset(i+1,s,ans+ch);
    }
    public static void main(String [] args){
        String s="anshika";
        arr=new ArrayList<>();
        print_subset(0,s,"");
        System.out.println(arr);
    }
}