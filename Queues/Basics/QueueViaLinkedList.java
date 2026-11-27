package Queues.Basics;

class Node {
  int val;
  Node next;

  Node(int val) {
    this.val = val;
  }
}

class MyQueue {

  Node head;
  Node tail;
  int size;

  void add(int val) {
    Node temp = new Node(val);
    if (size == 0)
      head = tail = temp;
    else {
      tail.next = temp;
      tail = tail.next;
    }
    size++;
  }

  int remove() {
    if (size > 1) {
      int x = head.val;
      head = head.next;
      size--;
      return x;
    } else if (size == 1) {
      int x = head.val;
      head = tail = null;
      size--;
      return x;
    } else {
      return -1;
    }

  }

  int peek() {
    if (head != null)
      return head.val;
    else
      return -1;
  }

  void display() {
    Node temp = head;
    while (temp != null) {
      System.out.print(temp.val + " ");
      temp = temp.next;

    }
    System.out.println();
  }

}

public class QueueViaLinkedList {
  public static void main(String[] args) {
    MyQueue q = new MyQueue();
    q.add(20);
    q.add(30);
    q.add(40);
    q.add(50);

    q.display() ;
    q.remove() ;
    q.display();
    System.out.println(q.peek());
  }

}
