import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class question extends JFrame implements KeyListener{
    JLabel f,se,r;
    JTextField txtf,txts,txtr;
    JButton a;
    question(){
        setTitle("handle event");
        setSize(500,400);
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f=new JLabel("First Number");
        txtf=new JTextField(30);
        se=new JLabel("Second Number");
        txts=new JTextField(30);
        r=new JLabel("Result");
        txtr=new JTextField(30);
        a=new JButton("calculate");
       
        a.addKeyListener(this);
        txtf.addKeyListener(this);
        txts.addKeyListener(this);
       // a.addKeyListener(this);
        //m.addKeyListener(this);
        //s.addKeyListener(this);
          //d.addKeyListener(this);
        setLayout(new FlowLayout(FlowLayout.LEFT,100,20));
        add(f);add(txtf);add(se);add(txts);add(r);add(txtr);add(a);
        setVisible(true);
    }
    public void keyPressed(KeyEvent ae){
        int x,y,z=0;
        x=Integer.parseInt(txtf.getText());
        y=Integer.parseInt(txts.getText());
        if(ae.getKeyChar()=='a'){
        z=x+y;}
        else if(ae.getKeyChar()=='s')
       { z=x-y;}
        else if(ae.getKeyChar()=='m')
        {
            z=x*y;
            
            }
         
         else if (ae.getKeyChar()=='d')
         {
        z=x/y;
        }
        else{
          txtr.setText("pressed only a,s,m,d");
          return;
        }
        txtr.setText(String.valueOf(z));

    }
    public void keyReleased(KeyEvent ae){}
    public void keyTyped(KeyEvent ae){}
    public static void main(String []arg){
        question q=new question();
    }
}