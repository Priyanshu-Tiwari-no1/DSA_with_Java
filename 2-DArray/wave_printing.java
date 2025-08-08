public class wave_printing {
    public static void print(int[][] arr,int m,int n){
   
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static void main(String[] args) {

        int[][] arr={{1,2,3},{9,8,7},{7,6,5}};
        int m=arr.length;
       int  n=arr[0].length;
        print(arr,m,n);
        for(int i=0;i<n;i++){
            if(i%2==0){
                for(int j=0;j<m;j++){
                    System.out.print(arr[j][i]+" ");
                }
            }
            else{
                for(int j=m-1;j>=0;j--){
                    System.out.print(arr[j][i]+" ");
                }
            }
        }
        

    }
}
