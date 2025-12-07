import java.awt.*;
import javax.swing.*;
 public class lgform extends JFrame {
     JLabel iname,ipass,igender,icountry,ihobby;
  JTextField txtname;
  JPasswordField txtpass;
  JRadioButton fm,m;
  ButtonGroup bg;
  JComboBox cmb;
  JCheckBox wr,re,pl,gym;
  JSlider sl;
  JButton s;
  lgform(){
    setSize(600,400);
    setLayout(null);
    setDefaultLookAndFeelDecorated(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setTitle("campus from");
    //create for name ..
    iname=new JLabel("NAME");
    iname.setBounds(20,20,100,20);
    txtname=new JTextField(40);
    txtname.setBounds(120,20, 100, 20);
     add(iname);
     add(txtname);
    
    ipass=new JLabel("password");
    ipass.setBounds(20,50,100,20);
    txtpass=new JPasswordField(30);
    txtpass.setBounds(120,50,100,20);
    add(ipass);
    add(txtpass);

    igender=new JLabel("Gender");
    igender.setBounds(20,80,100,20);
    fm=new JRadioButton("female");
    fm.setBounds(120,80,100,20);
    m=new JRadioButton("Male");
    m.setBounds(250,80,100,20);
    bg=new ButtonGroup();
    bg.add(fm);
    bg.add(m);
    add(igender);
    add(fm);
    add(m);

    icountry=new JLabel("select country");
    cmb=new JComboBox();
    cmb.addItem("Nepal");
    cmb.addItem("India");
    cmb.addItem("Chaina");
    cmb.addItem("USA");
    icountry.setBounds(20,100,100,20);
    cmb.setBounds(120,100,100,20);
    add(icountry);
    add(cmb);

    ihobby=new JLabel("Hobbies");
    wr=new JCheckBox("Write");
    re=new JCheckBox("Read");
    pl=new JCheckBox("Play");
  gym=new JCheckBox("gymer");
  ihobby.setBounds(20,150,100,20);
  wr.setBounds(160,150,100,20);
  re.setBounds(270,150,100,20);
  pl.setBounds(370,150,100,20);
  gym.setBounds(470,150,100,20);
  add(ihobby);
  add(wr);add(re);add(pl);add(gym);

   sl=new JSlider();
   sl.setBounds(20,180,300,20);
   add(sl);


   s=new JButton("Submit");
   s.setBounds(20,200,80,20);
   add(s);
   
    setVisible(true);
  
  }
  public static void main(String []arg)
  {
    lgform l1=new lgform();
      
  }
    
}