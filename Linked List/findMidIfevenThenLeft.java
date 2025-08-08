class Node{
    Node next;
    int val;
    Node(int val){
        this.val=val;
    }
}

class solution{
    public Node middleNode(Node head){
       Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next.next!=null ){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}

public class findMidIfevenThenLeft {
    Node head;
    public static void main(String[] args) {
        findMidIfevenThenLeft list=new findMidIfevenThenLeft();
        list.head = new Node(1);
        list.head.next = new Node(2);
        list.head.next.next = new Node(3);
        list.head.next.next.next = new Node(4);
        list.head.next.next.next.next = new Node(5);
        list.head.next.next.next.next.next = new Node(6);
       
        solution md=new solution();
        Node ans=md.middleNode(list.head);
        System.out.println("the left middle value of even length linked list is:"+ans.val);
    }
}
