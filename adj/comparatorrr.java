import java.util.*;
class comp {
    private String name;
    private int rollno;

    comp(String name,int rollno) {
        this.name=name;
        this.rollno= rollno;
    }
    void display()
    {
        System.out.println("name is : "+name+" rollno: "+rollno);
    }


static class nameComparator implements Comparator<comp>
{
    public int compare(comp e1,comp e2)


    {
        return e1.name.compareTo(e2.name);
    }
}
static class rollnocompareto implements Comparator<comp>
{
    public int compare(comp e1,comp e2)
    {
        return Integer.compare(e1.rollno,e2.rollno);
    }
}
}
class comparatorrr
{
    public static void main(String[] args) {
        

        ArrayList<comp> al =new ArrayList<comp>();


        al.add(new comp("vishnu", 18));
        al.add(new comp("keshav", 17));


        Iterator<comp> it1=al.iterator();
        System.out.println("before sorting");
        while(it1.hasNext())
        {
            it1.next().display();
        }
     
        System.out.println("AFTER SORTING");
        
        System.out.println("name comparator");
        Collections.sort(al,new comp.nameComparator());
         it1=al.iterator();
        while(it1.hasNext())
        {
            it1.next().display();
        }

        System.out.println("rollno comparator");
        Collections.sort(al,new comp.rollnocompareto());
        it1=al.iterator();
        while(it1.hasNext())
        {
            it1.next().display();
        }
    }
}
