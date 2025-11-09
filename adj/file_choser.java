import java.awt.FlowLayout;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;
import javax.swing.*;
class file_choser extends JFrame implements ActionListener
{
    JButton b;
    
    JScrollPane sp;
    JFileChooser fc;
    JTextArea ta;



    file_choser()
    {
        b = new JButton("open the button");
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

            if(fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION )
            {
                path = fc.getSelectedFile().getAbsolutePath();
                Scanner sc = new Scanner(new File(path));

                while(sc.hasNext())
                {
                    str= str+sc.nextLine() + "\n";

                }
                

            }
            ta.setText(str);

        }
        catch(FileNotFoundException e)
        {
            System.out.println("error in the file: "+e);
        }
    }

    public static void main(String[] args) {

        file_choser c= new file_choser();
        
    }
}