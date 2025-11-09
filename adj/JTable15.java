import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class JTable15 extends JFrame
{
    JFrame f;

    JTable15(){
        f=new JFrame();

    JScrollPane sp;
    String ROWS[][]={{"1","qw","csm"},
    {"2","rt","csn"},
    {"3","ty","csd"}};

    String cols[]={"sno","name","brach"};

    JTable table=new JTable(ROWS,cols);
    table.setBounds(100,100,200,300);
    sp= new JScrollPane(table);
    f.add(sp);
    setLayout(new FlowLayout4());
    f.setSize(500,500);
    f.setVisible(true);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
    







    public static void main(String[] args) {
        JTable15 t=new JTable15();
    }
}