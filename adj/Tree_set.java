import java.util.*;
class Student implements Comparable<Student>
{
    private String Studentname;
    private int Rollno;


    Student(String Sname,int rollno)
    {
        Studentname = Sname;
        Rollno = rollno;
    }
    void dispData()
    {
        System.out.println("name: "+Studentname+"rollno: "+Rollno);
    }

    public int compareTo(Student s)
    {
        return (Studentname.compareTo(s.Studentname));
    }
}
public class Tree_set {
    public static void main(String[] args) {

        TreeSet<Student> ts= new TreeSet<Student>();

        Student s1= new Student("vishnu",18);
        Student s2 =new Student("keshav",17);
        Student s3 =new Student("deekshit",05);
        Student s4 =new Student("sahith",52);

        ts.add(s1);
        ts.add(s2);
        ts.add(s3);
        ts.add(s4);

        Iterator<Student> it1 = ts.iterator();

        while(it1.hasNext())
        {
            it1.next().dispData();
        }  
        
    }
}
