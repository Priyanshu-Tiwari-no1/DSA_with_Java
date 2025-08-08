class Node {
  int val;
  Node next;

  // Constructor to create a new node
  Node(int val) {
      this.val = val;
      next = null;
  }
}

class allMethodDefinition{
  private Node head;
  private Node tail;
  private int size;

  void insertAtStart(int val)
  {
    Node temp=new Node(val);
    if(head==null)head=tail=temp;
    else{
      temp.next=head;
      head=temp;
    }size++;
  }
 void insertAtEnd(int val){
  Node temp=new Node(val);
  if(head==null)head=tail=temp;
  else{
    tail.next=temp;
    tail=temp;
  }size++;
 }
 void deleteAtIndex(int idx)
 {
  Node prev=head;
  Node curr=head;
  for(int i=1;i<=idx;i++ ){
    prev=curr;
    curr=curr.next;
  }
  prev.next=curr.next;
 }

int getElement(int idx){
  if(idx==size-1)return tail.val;
  if(idx>=size || idx<0){
    throw new Error("Bhai sahab error h length ya index me...");
  }
  Node temp=head;
  for(int i=1;i<=idx;i++) 
     { temp=temp.next;}
  return temp.val;
}

void set(int idx,int val) //throws Error
{
  if(idx==size-1){
    tail.val=val;
  }
  if(idx>=size||idx<0){
    throw new Error("Error h bhai");
  }
  Node temp=head;
  for(int i=1;i<=idx;i++){
    temp=temp.next;
  }
  temp.val=val;
}

  void display(){
    Node temp=head;
    while(temp!=null){
      System.out.print(temp.val+" ");
      temp=temp.next;
    }
    System.out.println();
  }

  int getSize(){
    return size;
  }
}
class singlyLinkedListIntro{
 public static void main(String[] args) {
  allMethodDefinition list=new allMethodDefinition();
        list.insertAtStart(10);
        list.insertAtStart(11);
        list.insertAtStart(12);
        list.insertAtStart(13);
        System.out.println(list.getSize());
        list.display();
        list.insertAtEnd(12);
        System.out.println(list.getSize());
        list.display();
        System.out.println(list.getElement(1));
        list.deleteAtIndex(1);
        list.display();
        list.set(2,999);
        list.display();
        
         
 }
}