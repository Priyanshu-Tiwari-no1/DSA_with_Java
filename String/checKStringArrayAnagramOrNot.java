import java.util.Arrays;

public class checKStringArrayAnagramOrNot {
    public static void main(String[] args) {
        String[] str={"RAMA","MARA","RAaM","MRaA","RMAA","ARMA"};
        int n=str.length;
        boolean flag=true;
        for(int i=0;i<n-1;i++)
        {
        char[] a=str[i].toLowerCase().toCharArray();
        char[] b=str[i+1].toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if(a.length!=b.length) 
        {
            flag=false;
            break;
        }
        for(int j=0;j<a.length;j++){
            if(a[j]!=b[j]) flag=false;
        }
        }
        if(flag==true){
            System.out.println("String elements is anagram..");
        }
        else
         System.out.println("String element is not anagram....");
    }
}
