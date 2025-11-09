import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Calendar;
import javax.lang.model.util.ElementScanner14;

class First_frame extends JFrame{

    JLabel l1;
    First_frame()
    {
        l1= new JLabel();
        add(l1);
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
    void getTime(){
        String str;

        Calendar time=Calendar.getInstance();

        int hours = time.get(Calendar.HOUR_OF_DAY);
        if(hours<12)
        {
            str="good morning";
        }
        else if(hours > 12 && hours < 16)
        {
            str = " good afternoon";

        }
        else
        {
            str=" good evening";

        }
        l1.setText(str);


    }
    public static void main(String[] args) {
        First_frame f=new First_frame();
        f.getTime();
    }
}