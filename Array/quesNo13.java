
//the currect code of given code
public class quesNo13 {
    public static Double getAverage(int[] arr,int size){
       double sum=0;
           for(int i=0;i<size;i++){
             sum+=arr[i];
           }
           return sum/size;
    }
    public static void main(String [] args){
        int[] balance={1000,2,3,17,50};
        double avg;

        avg=getAverage(balance,5);
        System.out.println("Average value is : "+avg);
    }
}
