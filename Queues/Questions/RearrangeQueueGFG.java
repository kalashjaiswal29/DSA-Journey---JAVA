// Interleave the First Half of the Queue with Second Half

class Solution {
    public void rearrangeQueue(Queue<Integer> q) {
        // code here
        Queue<Integer> q1 = new LinkedList<>() ;
        int i = 1 ;
        int size = (q.size()/2) ;
        while(i <= size){
            q1.add(q.remove()) ;
            i++ ;
        }
        
        while(q1.size() > 0){
            q.add(q1.remove()) ;
            q.add(q.remove()) ;
            
        }
    }
}
