import java.awt.*;
import javax.swing.*;

public class lay extends JFrame {

    public lay() {
        setTitle("FlowLayout Example");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.LEFT));

        JButton b1 = new JButton("First");
        JButton b2 = new JButton("Fir");
        JButton b3 = new JButton("Third");

        add(b1);
        add(b2);
        add(b3);

        setVisible(true);
    }

    public static void main(String[] arg) {
        new lay();
    }
}
