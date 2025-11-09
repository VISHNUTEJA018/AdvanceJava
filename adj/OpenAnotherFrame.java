import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class OpenAnotherFrame extends JFrame{
    JButton b1;

    OpenAnotherFrame()
    {
        setLayout(new FlowLayout4());
        b1 = new JButton("click to open frame");

        add(b1);
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae)
            {
                new Arithematic_operations2();
            }
        });

        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }    
    public static void main(String[] args) {
        OpenAnotherFrame a =new OpenAnotherFrame();
    }
}
