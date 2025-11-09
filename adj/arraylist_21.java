import java.util.*;

class arraylist_21
{
    public static void main(String[] args) {
        
        ArrayList<Integer> arr= new ArrayList<Integer>();

        
        //now adding the elements to the array
        arr.add(1);
        arr.add(2);
        arr.add(34);
        arr.add(23);
        arr.add(23);

        System.out.println("empty or not: "+arr.isEmpty());
        System.out.println("after inserting the elements the size is : "+arr.size());

        //now print the elements using for loop
        System.out.println("printing for loop");
        for(int i=0;i<arr.size();i++)
        {
            System.out.println(arr.get(i));
        }

        //for each loop
        System.out.println("printing for each loop");
        for(Integer d: arr)
        {
            System.out.println(d);
        }

        //now print using iterator
        System.out.println("printin iterator");
        Iterator<Integer> it1= arr.iterator();

        while(it1.hasNext())
        {
            System.out.println(it1.next()+" ");

        }

        //now print using list iterator
        System.out.println("priting list iterator");
        ListIterator<Integer> it2= arr.listIterator();
        while(it2.hasNext())
        {
            System.out.println(it2.next());
        }

        //printing in previous order
        System.out.println("printing in previous order..");
        while(it2.hasPrevious())
        {
            System.out.println(it2.previous()+" ");
        }


        //now sorting the elements
        Collections.sort(arr);
        System.out.println("after sorting the array elements..");
        for(Integer i: arr)
            System.out.println(i);






    }
}