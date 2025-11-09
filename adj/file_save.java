import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.*;
class file_save extends JFrame implements ActionListener
{
    JButton b;
    
    JScrollPane sp;
    JFileChooser fc;
    JTextArea ta;



    file_save()
    {
        b = new JButton("press to save the content");
        ta= new JTextArea(20,30);
        sp = new JScrollPane(ta);

        add(b);
        add(sp);
        //add(ta);
        //add(t);
        b.addActionListener(this);

        setLayout(new FlowLayout());
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }


    public void actionPerformed(ActionEvent ae)
    {
        fc = new JFileChooser();
        String str = "",path;
        try{

            if(fc .showSaveDialog(null) == JFileChooser.APPROVE_OPTION )
            {
                path = fc.getSelectedFile().getAbsolutePath();
                FileWriter fw = new FileWriter(path);
                
                fw.write(ta.getText());
                fw.close();

            }
            ta.setText(str);

        }
        catch(Exception e)
        {
            System.out.println("error in the file: "+e);
        }
    }

    public static void main(String[] args) {

        file_save  fc = new file_save();        
    }
}