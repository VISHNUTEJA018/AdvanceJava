import javax.swing.*;
import java.awt.event.*;

public class window_adapter8 extends JFrame {
    window_adapter8() {
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.out.println("Window is closing...");
                System.exit(0);
            }

            public void windowOpened(WindowEvent e) {
                System.out.println("Window is opened...");
            }

            public void windowActivated(WindowEvent e) {
                System.out.println("Window is activated...");
            }

            public void windowDeactivated(WindowEvent e) {
                System.out.println("Window is deactivated...");
            }
        });

        setSize(500, 500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new window_adapter8();
    }
}