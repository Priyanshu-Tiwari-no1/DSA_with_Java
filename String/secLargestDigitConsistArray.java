public class secLargestDigitConsistArray {
    public static int getsecLargest(String str){
        int n=str.length();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int digit=str.charAt(i)-'0';
            if(digit>max) max=digit;
        }
    
    int smax=Integer.MIN_VALUE;
    for(int i=0;i<n;i++){
        //charcter 0 has unicode value 48 after minus,gives original value of digit not ascii
        int digit=str.charAt(i)-'0';
        if(digit>smax  && digit!=max )
          smax=digit;
     }
     return smax;
    }
    public static void main(String[] args) {
        String s="87965431";
        int n=s.length();
        int seclargest=getsecLargest(s);
        System.out.println(seclargest+" is the second largest digit in String.");
 }
}
