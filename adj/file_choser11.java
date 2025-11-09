import java.awt.FlowLayout;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;
import javax.swing.*;
class file_choser11 extends JFrame implements ActionListener{

    JScrollPane sp;
    JTextArea ta;
    JButton b;
    JFileChooser fc;

    file_choser11()
    {

        b=new JButton("click to open");
        ta=new JTextArea(20,30);

        //here we are adding the text area to the scroll pane
        //sp =new JScrollPane(ta);
        sp= new JScrollPane(ta);

        

        b.addActionListener(this);

        add(b);
        add(sp);
        

        setLayout(new FlowLayout());
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



    }
    public void actionPerformed(ActionEvent ae)
    {
        String str=" ",path;
        fc = new JFileChooser();
        try{
            if(fc.showOpenDialog(null)== JFileChooser.APPROVE_OPTION)
            {
                path = fc.getSelectedFile().getAbsolutePath();
                
                Scanner sc=new Scanner(new File(path));
                while(sc.hasNext())
                {
                    str = str+ sc.nextLine();
                }
            }

            ta.setText(str);



        }
        catch(Exception e){
            System.out.println("exception: "+e);

        }

    }

    public static void main(String[] args) {

        file_choser11 a=new file_choser11();

        
    }

}