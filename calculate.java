import javax.swing.*;
import java.awt.*;
public class calculate extends JFrame{
    JLabel P,T,R;
    JTextField ip,it,ir;
    JButton B;
    calculate(){
        setTitle("CAlCULATOR");
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setSize(600,400);
        setDefaultLookAndFeelDecorated(true);
        JFrame frame = new JFrame();
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       P=new JLabel("principle");
       ip=new JTextField(30);
       T=new JLabel("Time");
       it=new JTextField(30);
       R=new JLabel("Rate");
       ir=new JTextField(30);

       

        B=new JButton("Calculate");
        add(P);
        add(ip);
        add(T);
        add(it);
        add(R);
        add(ir);
        add(B);
        setVisible(true);
        


    }
    public static void main(String []arg){
        calculate cal=new calculate();
        
    }
    
}