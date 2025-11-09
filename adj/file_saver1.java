import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
public class file_saver1 extends JFrame implements ActionListener{

    JButton b;
    JTextArea ta;
    JScrollPane sp;
    JFileChooser fc;
    file_saver1(){

        b= new JButton("click to save");
        ta=new JTextArea(20,30);
        sp = new JScrollPane(ta);

        setLayout(new FlowLayout4());
        add(b);
        add(sp);

        b.addActionListener(this);
        
        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        }
         public void actionPerformed(ActionEvent ae)
        {
            fc = new JFileChooser();
            String str=" ",path;
            try{


            if(fc.showSaveDialog(null) == JFileChooser.APPROVE_OPTION)
            {
                path =fc.getSelectedFile().getAbsolutePath();

                FileWriter fw = new FileWriter(path);

                fw.write(ta.getText());
                fw.close();
           }
           ta.setText(str);
        }catch(Exception e)
        {
            System.out.println(e);
        }


        
    }

    public static void main(String[] args) {

        file_saver1 a=new file_saver1();
        
    }
}
