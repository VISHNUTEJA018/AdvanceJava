import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;


public class Hash_Map {
    public static void main(String[] args) {
        
        HashMap<Integer, String> hm=new HashMap<Integer,String>();

        hm.put(10,"vishnu");
        hm.put(20,"csm");
        hm.put(30,"csd");
        hm.put(40,"cso");
        hm.put(50,"csn");

        System.out.println("the hash map is: "+hm);

        //create a set
        Set<Integer> s = hm.keySet();

        System.out.println("The size of the hashmap is: "+hm.size());
        //declare the iterator
        Iterator<Integer> it1 = s.iterator();


        //now iterate the hashmap
        while(it1.hasNext())
        {
            int key = it1.next();
            System.out.println(key+" -> "+hm.get(key) );
        }
        //now with map entry we iterate
        for(Map.Entry<Integer,String> e: hm.entrySet())
        {
            System.out.println("key: "+ e.getKey());
            System.out.println("value: "+ e.getValue());
        }
        
        int key = 20;
        System.out.println(hm.remove(key));

        if(hm.containsKey(key))
        {
            System.out.println("hashmap has: "+hm.get(key));
        }
        else{
            System.out.println("it has no key");
        }

        System.out.println("size after: "+hm.size());


    }
}
