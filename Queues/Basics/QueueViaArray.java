package Queues.Basics;

class ArrayQueue{

  int arr[] ;
  int f ;
  int r ;
  int size ;


  ArrayQueue(int capacity){
    arr = new int[capacity] ;
  }

  void add(int val) {
    if(size == arr.length) {
      System.out.println("Queue is full😒"); 
      return ;

    }
    else{
      arr[r++] = val ;
      if(r == arr.length) r = 0 ;
      size++ ;

  
  }
  }


  int remove() {
    if(size == 0){
      System.out.println("Queue is empty");
      return -1;
    }else{
      int val = arr[f] ;
      if(f == arr.length - 1) f = 0 ; 
      else f++ ;
      return val ;
    }
  }





}

public class QueueViaArray {
  public static void main(String[] args) {
    ArrayQueue q = new ArrayQueue(5) ;
  }
}
