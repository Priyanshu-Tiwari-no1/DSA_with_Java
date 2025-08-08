class productOfElement{
    public static int product(int[] arr,int n)
    {
        int p=1;
        for(int i=0;i<n;i++)
        {   p*=arr[i];
        }
        return p;
    }
    public static void main(String [] args){
        int[] arr={4,6,5};
        int  n=arr.length;
        int prod=product(arr,n);
        System.out.println(" Product of array is: "+prod);
    }
}