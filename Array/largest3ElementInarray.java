public class largest3ElementInarray {
    public static int[] threeLargerstNum(int[] arr,int n){
        int[] ans=new int[3];
        int max1=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            max1=Math.max(max1, arr[i]);
        }
        ans[0]=max1;
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]!=max1)
            max2=Math.max(max2, arr[i]);
        }
        ans[1]=max2;
        int max3=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]!=max2 && arr[i]!=max1)
            max3=Math.max(max3, arr[i]);
        }  ans[2]=max3;
       return ans;
    }
    public static void main(String[] args) {
        int[] arr = {2, 13, 12, 15, 12, 17,18,38,13,14}; 
        int n = arr.length;
        int[] nums= threeLargerstNum(arr, n);  
        for(int i=0;i<3;i++)
        System.out.println(nums[i]); 
    }
}
