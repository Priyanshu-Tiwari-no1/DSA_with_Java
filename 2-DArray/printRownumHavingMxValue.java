public class printRownumHavingMxValue {
    public static int find_maxEleRow(int[][] arr)
    {
        int m=arr.length,n=arr[0].length;
        int max=Integer.MIN_VALUE;
        int maxRow=-1;
        //find the maximum element
        for( int i=m-1;i>=0;i--){
          for( int j=0;j<n;j++){
          if(arr[i][j]>max){
              max=arr[i][j];  
               maxRow=i;
            }
          }
        }
      return maxRow;
    }
        public static void main(String[] args){
          int[][] arr={{1,344,4,6},{2,4,5,7},{3,115,6,8},{4,6,17,9}};
         int ans= find_maxEleRow(arr);
         System.out.println("the row of maxElement is:"+ans);
        }
    }
    

