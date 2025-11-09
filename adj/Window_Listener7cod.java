import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Window_Listener7cod extends JFrame implements WindowListener
{

    Window_Listener7cod()
    {
        addWindowListener(this);
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void windowOpened(WindowEvent e)
    {
        System.out.println("widow opened");
    }
    public void windowClosing(WindowEvent e)
    {
        System.out.println("window closing");
    }
    public void windowClosed(WindowEvent e)
    {
        System.out.println("window closed");
    }
    public void windowIconified(WindowEvent e)
    {
        System.out.println("window iconified");
    }
    public void windowDeiconified(WindowEvent e)
    {
        System.out.println("window deiconified");
    }
    public void windowActivated(WindowEvent e)
    {
        System.out.println("window activated");
    }
    public void windowDeactivated(WindowEvent e)
    {
        System.out.println("window deactivated");
    }
    public static void main(String[] args) {
        new Window_Listener7cod();
    }
}