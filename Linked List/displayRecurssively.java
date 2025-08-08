class Node{
        int val;
        Node next;
        Node(int val){
             this.val=val;
      }
    }

    public class displayRecurssively {

        public static void print(Node head)
        {  
        if(head==null)return;
        System.out.println(head.val);
        print(head.next);
    
        }
     public static void main(String[] args) {
        Node a=new Node(105);
        Node b=new Node(100);
        Node c=new Node(95);
        Node d=new Node(90);
        Node e=new Node(85);
        Node f=new Node(80);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        print(a);
     }
    }
