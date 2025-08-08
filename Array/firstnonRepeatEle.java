public class firstnonRepeatEle {
  public static int findFirstNonRepeatEle(int[] arr, int n) {
    for (int i = 0; i < n; i++) {
        boolean isRepeated = false;
        // Check if arr[i] is repeated in the rest of the array
        for (int j = 0; j < n; j++) {
            if (i != j && arr[i] == arr[j]) {
                isRepeated = true;
                break;  
            }
        }
        if (!isRepeated) {
            return arr[i];
        }
    }
    return -1;
}
    public static void main(String args[]){
      int [] arr={12,13,14,15,15,12,16,13,14,17,18,29};
      int n=arr.length;
      int ans=findFirstNonRepeatEle(arr,n);
      if(ans==-1)
      System.out.println("Every Elements are repeating here.");
      else
      System.out.println(ans +" is non repeating element.");
    }
}
