class dNode {
  int val;
  dNode next;
  dNode prev;

  dNode(int val) {
      this.val = val;
  }
}

class DLL {
  dNode head;
  dNode tail;
  int size;

  public static void print(dNode head) {
      dNode temp = head;
      while (temp != null) {
          System.out.print(temp.val + " ");
          temp = temp.next;
      }
      System.out.println();
  }

  void display(dNode node) {
      if (node == null) {
          System.out.println("List is empty");
          return;
      }

      dNode temp = node;
      while (temp.prev != null) {
          temp = temp.prev; // Move to the head of the list
      }
      print(temp);
  }

  public static void reverseLL(dNode tail) {
      dNode temp = tail;
      while (temp != null) {
          System.out.print(temp.val + " ");
          temp = temp.prev;
      }
      System.out.println();
  }

  public void printLL(dNode head) {
      print(head);
  }

  void insertAtTail(int val) {
      dNode temp = new dNode(val);
      if (size == 0) {
          head = tail = temp; // Set both head and tail when list is empty
      } else {
          tail.next = temp;
          temp.prev = tail;
          tail = temp; // Update tail to the new node
      }
      size++;
  }

  void insertAtHead(int val) {
      dNode temp = new dNode(val);
      if (size == 0) {
          head = tail = temp;
      } else {
          head.prev = temp;
          temp.next = head;
          head = temp; // Update head to the new node
      }
      size++;
  }

  void insertAtIdx(dNode idx, int val) {
      if (idx == null) return;

      dNode temp = new dNode(val);
      if (idx == head) { // Insert at head
          insertAtHead(val);
          return;
      }

      dNode x = head;
      while (x != null && x != idx) {
          x = x.next;
      }

      if (x != null) { // Valid index found
          dNode y = x.next;
          x.next = temp;
          temp.prev = x;
          if (y != null) {
              temp.next = y;
              y.prev = temp;
          } else {
              tail = temp; // Update tail if inserted at the end
          }
          size++;
      }
  }

  void deleteAtIdx(dNode idx) {
      if (idx == null || head == null) return;

      if (idx == head) { // Deleting the head node
          head = head.next;
          if (head != null) {
              head.prev = null;
          } else {
              tail = null; // If the list becomes empty
          }
      } else if (idx == tail) { // Deleting the tail node
          tail = tail.prev;
          if (tail != null) {
              tail.next = null;
          } else {
              head = null; // If the list becomes empty
          }
      } else {
          if (idx.prev != null) {
              idx.prev.next = idx.next;
          }
          if (idx.next != null) {
              idx.next.prev = idx.prev;
          }
      }
      size--;
  }
}

public class ImplementLinkedList {
  public static void main(String[] args) {
      DLL list = new DLL();
      list.insertAtTail(10);
      list.insertAtTail(20);
      list.insertAtTail(30);
      list.printLL(list.head); // Output: 10 20 30
      list.display(list.head); // Output: 10 20 30
      list.reverseLL(list.tail); // Output: 30 20 10
      list.insertAtHead(5);
      list.printLL(list.head); // Output: 5 10 20 30
      dNode idx = list.head.next;
      list.insertAtIdx(idx, 15);
      list.printLL(list.head); // Output: 5 10 15 20 30
      list.deleteAtIdx(list.head.next.next); // Deleting 15
      list.printLL(list.head); // Output: 5 10 20 30
  }
}
