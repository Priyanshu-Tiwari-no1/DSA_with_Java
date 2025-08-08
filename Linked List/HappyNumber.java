class HappyNumber{
    public boolean isHappy(int n) {
      if(n==0 ||n==1)return true;
      int slow=n;
      int fast=squareofdigit(n);//if i write  "fast=n;" i got false in 19 
      while(fast!=1 && fast!=slow){
        slow=squareofdigit(slow);
        fast=squareofdigit(squareofdigit(fast));
      }  
     return fast==1;
    }
    public int squareofdigit(int n){
        int sum=0;
        while(n!=0){
            int rem=n%10;
            sum += rem*rem;
            n=n/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        HappyNumber s = new  HappyNumber();
        System.out.println("Is 19 a happy number? " + s.isHappy(19)); // Expected: true
        System.out.println("Is 4 a happy number? " + s.isHappy(4));   // Expected: false
        System.out.println("Is 1 a happy number? " + s.isHappy(1));   // Expected: true
        System.out.println("Is 2 a happy number? " + s.isHappy(2));   // Expected: false
        System.out.println("Is 7 a happy number? " + s.isHappy(7));   // Expected: true
    }
}
