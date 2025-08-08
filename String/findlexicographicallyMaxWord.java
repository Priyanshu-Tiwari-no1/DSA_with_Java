public class findlexicographicallyMaxWord {
    public static void main(String[] args) {
        String sentence="A quick brown fox jumps over the lazy dog";
        String maxWord=findMaxWord(sentence);
        System.out.println("The laxicographically maximum word is::"+maxWord); 
    }
    public static String findMaxWord(String sentence){
        String[] words=sentence.split(" ");
        String maxWord=words[0];
 
        for(String word:words)
        {
            if(word.compareTo(maxWord)>0){
               maxWord=word;
            }
        }
        return maxWord;
    }
}
