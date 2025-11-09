import java.util.*;
class student implements Comparable<student>
{
    private String name;
    private int rollno;

    student(String sname, int Rollno) {
        this.name = sname;
        this.rollno = Rollno;
    }

    void display()
    {
        System.out.println("name: "+this.name+"rollno: "+this.rollno);
    }
    public int compareTo(student s)
    {
        return s.name.compareTo(name);
    }
    
}
class comparablee
{
    public static void main(String[] args) {
        
        ArrayList<student> al =new ArrayList<>();

        al.add(new student("vishnu.", 18));
        al.add(new student("bob", 0));
        al.add(new student("keshav", 17));
        al.add(new student("hello", 45));

        Iterator<student> it1 = al.iterator();

        //before sort 
        System.out.println("arraylist before the data");
        while(it1.hasNext())
        {
            it1.next().display();
        }

        //after sorting
        Collections.sort(al);
        it1=al.iterator();
        System.out.println("after sorting");
        while(it1.hasNext())
        {
            it1.next().display();
        }



    }
}