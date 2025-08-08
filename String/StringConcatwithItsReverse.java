public class StringConcatwithItsReverse {
    
  public static void swap(int i,int j,StringBuilder str){
    char temp=str.charAt(i);
    str.setCharAt(i,str.charAt(j));
    str.setCharAt(j, temp);
 }
 
 public static String reverse(int i,int j,StringBuilder str){
     while(i<=j){
         swap(i,j,str);
         i++;
         j--;
     }
     return str.toString();
 }

 public static void main(String[] args) {
     StringBuilder sb=new StringBuilder("Bajrangbali");
     String result=sb.toString();
     int n=sb.length();
     int i=0,j=n-1;
     result+=reverse(i,j,sb);
     System.out.println(result);
 }
}
