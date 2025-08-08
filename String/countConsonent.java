import java.util.HashSet;
import java.util.Set;

class countConsonent{
    public static void main(String[] args) {
        String s="jai Mata DI";
        int n=s.length();
        Set<Character>vowels=new HashSet<>();
         vowels.add('a');
         vowels.add('e');
         vowels.add('i');
         vowels.add('o');
         vowels.add('u');
         vowels.add('A');
         vowels.add('E');
         vowels.add('I');
         vowels.add('O');
         vowels.add('U');
        
        int count=0;
        for(int i=0;i<n;i++){
            char a=s.charAt(i);
            if(!vowels.contains(a) && a!=' '){
            count++;
        }
      }
      System.out.println(count);
    }
}
   