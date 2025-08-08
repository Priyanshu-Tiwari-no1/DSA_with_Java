public class convertAscii {
    public static int stringtoInt(String s){
        int result=0;
        int sign=1;

        if(s.charAt(0)=='-'){
            sign=-1;
            s=s.substring(1);
        }
    
    for(int i=0;i<s.length();i++){
        char c=s.charAt(i);
        if(c<'0' ||c>'9'){
            throw new IllegalArgumentException("Invalid character in string");
        }
        result=result*10+(c-'0');
    }
    return result*sign;
}

    
    public static void main(String[] args) {
        String s="-1237";
        System.out.println(stringtoInt(s));
        }
}

        

