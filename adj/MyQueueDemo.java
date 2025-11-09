import java.util.Iterator;
import java.util.PriorityQueue;

public class MyQueueDemo {
    public static void main(String[] args) {
        


        PriorityQueue<String> pq =new PriorityQueue<String>();
        pq.add("csm");
        pq.add("csn");
        pq.add("cso");
        pq.add("csd");
        pq.add("ce");
        pq.add("cse");

        System.out.println("queue size : "+ pq.size());
        
        Iterator<String> it= pq.iterator();
        
        while(it.hasNext())
        {
            System.out.println( it.next());
        }       

        System.out.println("top element: "+pq.offer(pq.peek())) ;
        
        it =pq.iterator();
        while(!pq.isEmpty())
        {
            System.out.println(pq.poll());
        }
        System.out.println(pq.size());

       
       
       


    }
}
