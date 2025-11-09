//import java.util.TreeMap;
import java.util.*;
public class Tree_Map {
    public static void main(String[] args) {

        TreeMap<Integer, String> tm = new TreeMap<Integer,String>();

        // Set<String> s=

        //adding the values to the tee map
        tm.put(10,"hello");
        tm.put(20,"bye");
        tm.put(30,"tata");
        tm.put(40,"dododod");
        tm.put(50,"bob");

        Set<Integer> s= tm.keySet();

        System.out.println("size of the treemap: "+tm.size());
        System.out.println("treemap values is: "+tm);

        Iterator<Integer> it1 = s.iterator();
        while(it1.hasNext())
        {
            int key = it1.next();
            System.out.println(key+" ->"+ tm.get(key));
        }

        int key = 40;

        tm.remove(key);

        if(tm.containsKey(key))
        {
            System.out.println("this contanis the key value");
        }
        else{
            System.out.println("this dosent contain the key value ");
        }

        System.out.println("size after deleting: "+tm.size());





    }
    
}
