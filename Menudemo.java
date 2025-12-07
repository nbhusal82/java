import java.awt.*;
import javax.swing.*;
class Menudemo extends JFrame
{  JMenuBar mb;
   JMenu fi,ed,ve,zm;
   JMenuItem mio,mis,in,out;
   
   Menudemo(){
    setSize(500,400);
    setTitle("Menu");
    setDefaultLookAndFeelDecorated(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    mb=new JMenuBar();
    fi=new JMenu("File");
    ed=new JMenu("Edit");
    ve=new JMenu("View");
    zm=new JMenu("Zoom");
    mb.add(fi);
    mb.add(ed);
    mb.add(ve);
    mb.add(zm);

    mio=new JMenuItem("Open Folder");
    mis=new JMenuItem("Save");
    fi.add(mio);
    fi.add(mis);
    in=new JMenuItem("zoom_in");
    out=new JMenuItem("zoom_out");
    zm.add(in);
    zm.add(out);
    setJMenuBar(mb);
    setVisible(true);
   }
   public static void main (String[]arg)
   {
    Menudemo demo=new Menudemo();
   }

}