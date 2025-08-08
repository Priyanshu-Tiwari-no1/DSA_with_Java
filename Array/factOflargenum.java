import java.math.BigInteger;

class factOflargenum{
    public static BigInteger factorial(int n ){
        BigInteger result=BigInteger.ONE;
       for(int i=1;i<=n;i++){
        result=result.multiply(BigInteger.valueOf(i));
       }
       return result;
    }
    public static void main(String[] args){
        int n=100;
        BigInteger fac= factorial(n);
        System.out.println("factorial of long number is:"+fac );
    }
}