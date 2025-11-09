
import java.util.Iterator;
import java.util.Random;
import java.util.Stack;

class MystackDemo
{
    public static void main(String[] args)
    {

        Stack <Integer> s1 =new Stack <Integer>();

        System.out.println("capacity: "+ s1.capacity()+" size:"+ s1.isEmpty()
        +" Is stack empty: "+ s1.isEmpty());

        int size = new Random().nextInt(10)+1;

        for (int i=0;i<size;i++)
        {
            s1.push(new Random().nextInt(100));
        }

        Iterator <Integer> it1 =s1.iterator();
        System.out.println("size of the stack: "+s1.size());
        while(it1.hasNext())
        {
            System.out.print(it1.next()+" ");
        }
        // show the top element
        System.out.println();
        System.out.println(" The top element is: "+s1.peek());

        System.out.println(" poping the stack:");
        while(!s1.isEmpty())
        {
            System.out.print(s1.pop()+" ");
        }



    } 
}