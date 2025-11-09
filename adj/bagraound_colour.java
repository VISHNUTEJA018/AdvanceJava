import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class bagraound_colour extends JFrame{


    JMenuBar mb;
    JMenu m1;
    JMenuItem i1,i2,i3,i4;

    bagraound_colour() {

        mb=new JMenuBar();
        m1=new JMenu("colours");
        i1=new JMenuItem("Red");
        i2=new JMenuItem("Green");
        i3=new JMenuItem("Blue");
        i4=new JMenuItem("Yellow");


        i1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                getContentPane().setBackground(Color.RED);
            }
            
        });
        i2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                getContentPane().setBackground(Color.GREEN);
            }
        });
        i3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                getContentPane().setBackground(Color.BLUE);
            }
            
        });
        i4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                getContentPane().setBackground(Color.YELLOW);
            }
            
        });


        m1.add(i1);
        m1.add(i2);
        m1.add(i3);
        m1.add(i4);
        mb.add(m1);
        setJMenuBar(mb);
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public static void main(String[] args) {
        
        bagraound_colour bg=new bagraound_colour();

    }

    
    
}
