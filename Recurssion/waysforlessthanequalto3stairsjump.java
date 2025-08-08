

public class waysforlessthanequalto3stairsjump {
    public static int stairs(int n){
          if(n==3)return 4;
          if(n<3)return n;
         return stairs(n-1)+stairs(n-2)+(n-3);
    }
   public static void main(String[] args) {
    int p=stairs(6);
    System.out.println(" there are "+p+ " ways to jump stairs if i can 3 or lesser jump at a time.");
   }
}
