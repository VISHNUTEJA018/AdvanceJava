import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
class Arithematic_operations2 extends JFrame implements ActionListener {
    JLabel l1,l2,l3,l4;
    JTextField t1,t2,t3;
    JButton b1,b2,b3,b4;
    Arithematic_operations2(){

        setLayout(new FlowLayout());
        setTitle("Arithematic operations:");
        l1= new JLabel("Number 1");
        l2= new JLabel("number2");
        l3=new JLabel("Result");
        t1 =new JTextField(20);
        t2=new JTextField(20);
        t3=new JTextField(20);
        t3.setEditable(false);

        b1= new JButton("add");
        b2=new JButton("sub");
        b3=new JButton("mul");
        b4=new JButton("division");


        add(l1);
        add(t1);

        add(l2);
        add(t2);

        add(l3);
        add(t3);

        add(b1);
        b1.addActionListener(this);
        add(b2);
        b2.addActionListener(this);

        add(b3);
        b3.addActionListener(this);
        add(b4);
        b4.addActionListener(this);


        setSize(500,500);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void actionPerformed(ActionEvent ae){
        try{

        String str;
        int c=0;
        int a =Integer.parseInt(t1.getText());
        int b= Integer.parseInt(t2.getText());

        str=ae.getActionCommand();
        switch(str)
        {
            case "add":
                c=a+b;
                break;
            case "sub":
                c=a-b;
                break;
            case "Mul":
                c=a*b;
                break;
            case "Div":
                c=a/b;
                break;
        }
        t3.setText(c+" ");

    }catch(Exception e){
    System.out.println(e);
}

    public static void main(String[] args) {

      Arithematic_operations2  a=new Arithematic_operations2();




    }
}
