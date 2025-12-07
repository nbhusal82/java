import javax.swing.*;
import java.awt.*;
class colordemo extends JFrame{
    JColorChooser cc;
    JPanel p;
    JDialog d;
    colordemo(){
        setSize(500,400);
        setTitle("ColorChoose");
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        p=new JPanel();
        add(p);
        setVisible(true);

        cc=new JColorChooser();
        Color c=cc.showDialog(this,"Select new color..",Color.red);
        p.setBackground(c);
    }
    public static void main (String []arg){
        colordemo n=new colordemo();
    }
}