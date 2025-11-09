import javax.swing.*;
import java.awt.*;

class FlowLayout4 extends JFrame {
    JButton b1, b2;
    JLabel l1;
    JTextField t1;
    JToggleButton tb1;

    FlowLayout4() {
        // Set layout manager
        setLayout(new FlowLayout());
        setTitle("FlowLayout Example");

        // (i) Button with name Button1
        b1 = new JButton("Button1");

        // (ii) Button with any image
        ImageIcon buttonIcon = new ImageIcon("button.png");  // Place image in same folder
        b2 = new JButton(buttonIcon);

        // (iii) Label with any image
        ImageIcon labelIcon = new ImageIcon("label.png");   // Place image in same folder
        l1 = new JLabel(labelIcon);

        // (iv) TextField with default text “Welcome”
        t1 = new JTextField("Welcome", 15);

        // (v) ToggleButton with name TButton
        tb1 = new JToggleButton("TButton");

        // Add all components to the frame
        add(b1);
        add(b2);
        add(l1);
        add(t1);
        add(tb1);

        // Frame settings
        setSize(500, 400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new FlowLayout4();
    }
}