import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class ComboBox14 extends JFrame{

    JLabel l1;
    String colour[] ={"red","green","Blue","Yellow"};
    JComboBox<String> c=new JComboBox<String>(colour);

    ComboBox14()
    {
        setLayout(new FlowLayout4());
        l1 = new JLabel("choose colour");
        c.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent ae){

            String s= ""+c.getSelectedItem();
            if(s.equals("red"))
            {
                getContentPane().setBackground(Color.YELLOW);
            }
            else if(s.equals("green"))
            {
                getContentPane().setBackground(Color.GREEN);
            }
            else if(s.equals("Blue"))
            {
                getContentPane().setBackground(Color.BLUE);
            }
            else if(s.equals("Yellow"))
            {
                getContentPane().setBackground(Color.YELLOW);
            }
        }
            
        });

        add(l1);
        add(c);
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


    public static void main(String[] args) {

        ComboBox14 b=new ComboBox14();
        
    }
    
}
