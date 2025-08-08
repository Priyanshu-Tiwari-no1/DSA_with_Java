public class SubstringOnlyContainsVowel {
    public static void main(String[] args) {
        String str="Mala";
        //char[] ch={'a','e','i','o','u','A','E','I','O','U'};
        String subString;
        int k=1;
        while(k<=str.length()){
                for(int i=0;i<str.length();i++){
                    for(int j=i+1;j<=str.length();j++){
                        subString=str.substring(i, j);
                        if(subString.length()==k ){
                         subString=removeVowel(subString);
                         System.out.println(subString);
                        }
                    }
                }  
                    k++;
              }
    }
    public static String removeVowel(String s){
        return s.replaceAll("[aeiouAEIOU]", "");
    }
}
