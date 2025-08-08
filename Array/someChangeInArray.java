public class someChangeInArray {
    public static void changing(int[] arr,int n){
    for(int i=0;i<n;i++){
        if(i % 2 != 0)
       arr[i] *= 2;
        else
    arr[i] += 10;
    }
    }
        public static void main(String[] args) {
            int[] arr = {2, 4,5,7,8,12,4}; 
            int n = arr.length;
           changing(arr,n);
           for(int i=0;i<n;i++)
           System.out.print(arr[i]+" ");
    }
}
