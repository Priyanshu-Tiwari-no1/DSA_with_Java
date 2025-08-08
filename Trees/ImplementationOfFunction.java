import java.util.List;
import java.util.ArrayList;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
 class ImplementationOfFunction {
    public static void main(String[] args) 
   {
    Node a=new Node(1);
    Node b=new Node(4);
    Node c=new Node(3);
    Node d=new Node(2);
    Node e=new Node(6);
    Node f=new Node(5);
    Node g=new Node(0);
    a.left=b;a.right=c;
    b.left=d;b.right=e;
    c.left=f;c.right=g;
    display(a);
    int s= sum(a);
    System.out.println("Sum: "+s);
    int m=maxVal(a);
    System.out.println("Max val: "+m);
    int sz=size(a);
    System.out.println("Size: "+sz);
    int mlt=mult(a);
    System.out.println("Mult: "+mlt);
    int ml0=multAvoidZero(a);
    System.out.println("Mult with avoid zero: "+ml0);
    int kthele= kthSmallest( a, 3);
    System.out.println("kth smallest ele:"+kthele);

}

public static void display(Node root){
    if(root==null)return;
    System.out.println(root.val);
    display(root.left);
    display(root.right);
}

public  static int sum(Node root){
    int sum=0;
    if(root==null)return 0 ;
    sum=root.val+sum(root.left)+sum(root.right);
    return sum;
}

public static int maxVal(Node root){
    int max=Integer.MIN_VALUE;
    if(root==null) return Integer.MIN_VALUE;
    max=Math.max(root.val,Math.max( maxVal(root.left), maxVal(root.right)));
    return max;
}

public static int size(Node root){
    int size=0;
    if(root==null)return 0;
    size=1+ size(root.left)+size(root.right);
    return size;
}

public static int mult(Node root){
int mult=1;
if(root==null)return 1;
mult=root.val*mult(root.left)*mult(root.right);
return mult;
}

public static int multAvoidZero(Node root) {
    if (root == null) return 1; // identity for multiplication

    int left = multAvoidZero(root.left);
    int right = multAvoidZero(root.right);

    if (root.val == 0) return left * right; // skip current node's value
    return root.val * left * right;
}

    public static int helper(Node root,List<Integer> ans ,int k) {
      if(root==null) return 0;
      ans.add(root.val);
      helper( root.left,ans,k);
      helper( root.right,ans,k);
      return  ans.get(k-1);
    }
   public static int kthSmallest(Node root, int k) {
        List<Integer> ans=new ArrayList<>();
       return  helper( root,ans,k);
        
   }


}
