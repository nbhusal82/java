import java.event.*;
import java.awt.*;
import javax.swing;
class createcolor extends JFrame{
    JButton r,b,g;
    JPanel p;
    createcolor(){
        setSize(500,400);
        setTitle("color chose");
        setDefaultLookAndFeelDecorated("true");
        setDefaultCloseOperation(JFrame_EXIT_ON_CLOSED);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        p=JPanel();
        add(p);
        r=JButton("red");
        b=JButton("blue");
        g=JButton("green");
        add(r);
        add(b);add(g);
        setVisible(true);
    }
    public static void main (String []arg){

createcolor f=new createcolor();
    }
    
}