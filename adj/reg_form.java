import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
class reg_form extends JFrame{

    JMenuBar mb;
    JMenu m;
    JMenuItem i1,i2;


    public reg_form() {
        i1= new JMenuItem("red");
        i2= new JMenuItem("green");

        i1.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e)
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
    m = new JMenu("color");
    m.add(i1);
    m.add(i2);
    mb= new JMenuBar();
    mb.add(m);
    setJMenuBar(mb);
    setSize(500,500);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    


    


    public static void main(String[] args) {
        reg_form ob = new reg_form();

        
    }
}
