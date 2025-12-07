import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class ColorChooser extends JFrame implements ActionListener {
    JButton r, b, g;
    JPanel p;

    ColorChooser() {
        setSize(500, 400);
        setTitle("Color Chooser");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER));

        p = new JPanel();
        add(p);

        r = new JButton("RED");
        b = new JButton("BLUE");
        g = new JButton("GREEN");

        // Add action listeners
        r.addActionListener(this);
        b.addActionListener(this);
        g.addActionListener(this);

        add(r);
        add(b);
        add(g);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == r) {
            r.setBackground(Color.RED);
        } else if (e.getSource() == b) {
            b.setBackground(Color.BLUE);
        } else if (e.getSource() == g) {
            g.setBackground(Color.GREEN);
        }
    }

    public static void main(String[] args) {
        new ColorChooser();
    }
}