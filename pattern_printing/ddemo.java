public class ddemo {
    public int[] twosum(int[] arr, int x) {
        int[] ans=new int[2];
        int n=arr.length;
       for(int i=0;i<n;i++){
        boolean flag=false;
         for(int j=i+1;j<n;j++)
         {
            if( arr[i]+arr[j]==x)
            {
                   ans[0]=i;ans[1]=j;
                   flag=true;
                   break;
            }              
        }
        if(flag==true)break;
       }
       return ans;
    }
    public static void main(String[] args) {
        int[] arr={3,2,4};
        int t=6;
        ddemo d=new ddemo();
        int[] a=d.twosum(arr,t);
       
        System.out.println("the indices of these elements are :"+ a[0] +" and "+a[1]);
    }
}
