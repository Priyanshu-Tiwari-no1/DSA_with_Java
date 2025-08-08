class stringConversion{
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("A lazy fox jump on the tree.");
        int n=sb.length();
        for(int i=0;i<n;i++){
            if(i%2!=0 && sb.charAt(i)!=' '){
              sb.setCharAt(i, '#');
            }
          
        }
        System.err.println(sb);
    }
}