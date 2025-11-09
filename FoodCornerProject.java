package suzclass29;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerModel;
import javax.swing.SpinnerNumberModel;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
class mf extends JFrame implements ItemListener,ActionListener{// Actionlistener detect and handle button clicks or other actions 
    //image
    ImageIcon img1=new ImageIcon("C:\\Users\\HP\\Downloads\\Burger.jpeg");
    JLabel iml1 = new JLabel(img1);  // Wrap ImageIcon inside a JLabel
    ImageIcon img2=new ImageIcon("C:\\Users\\HP\\Downloads\\Pizza.jpeg");
    JLabel iml2 = new JLabel(img2); 
    ImageIcon img3=new ImageIcon("C:\\Users\\HP\\Downloads\\French Fry.jpeg");
    JLabel iml3= new JLabel(img3); 
    ImageIcon img4=new ImageIcon("C:\\Users\\HP\\Downloads\\Cold Drinks.jpeg");
    JLabel iml4= new JLabel(img4); 
    //container
    Container c;
    Font f=new Font("Arial",Font.BOLD,20);
    Font fn=new Font("Arial",Font.PLAIN,16);
    JLabel l1=new JLabel("Food Corner");
    JComboBox cmb=new JComboBox<>();
    //Spinner for selecting one from many
    SpinnerModel s=new SpinnerNumberModel(1,1,50,1);
    JSpinner sp=new JSpinner(s);
    //Radio Button to select
    JRadioButton large=new JRadioButton("Large");
    JRadioButton regular=new JRadioButton("Regular");
    JRadioButton small=new JRadioButton("small");
    //Button
    JButton b1=new JButton("Clear");
    JButton b2=new JButton("Add");
    JButton b3=new JButton("Bill");
    //For showing bill takeing JTextArea
    JTextArea dis1=new JTextArea("Foods\n");
    JTextArea dis2=new JTextArea("Price\n");
    final int pb=320;//final use instread of conatant key word
    final int pp=630;
    final int pf=120;
    final int pc=20;
    int flag=0;
    int count=0;
    double total=0;
    JCheckBox cv=new JCheckBox("VAT");
    public mf(){
        //Container
        c=getContentPane();
        c.setLayout(null);
        Color cc=new Color(182, 212, 190);
        c.setBackground(cc);
        //Label 
        l1.setFont(f);
        l1.setBounds(400,20,150,20);
        c.add(l1);
        //ComboBox
        cmb.addItem("Select Item");
        cmb.addItem("Burger");
        cmb.addItem("Pizza");
        cmb.addItem("French Fry");
        cmb.addItem("Cold Drinks");
        cmb.setBounds(50,60,150,40);
        cmb.setFont(fn);
        cmb.addItemListener(this);
        c.add(cmb);
        //image
        //1
       iml1.setVisible(false);
       iml1.setBounds(20, 350, img1.getIconWidth(), img1.getIconHeight());  // Set position and size
       c.add(iml1); 
       //2
       iml2.setVisible(false);
       iml2.setBounds(20, 350, img2.getIconWidth(), img2.getIconHeight());  // Set position and size
       c.add(iml2); 
       //3
       iml3.setVisible(false);
       iml3.setBounds(20, 350, img3.getIconWidth(), img3.getIconHeight());  // Set position and size
       c.add(iml3); 
       //4
        iml4.setVisible(false);
       iml4.setBounds(20, 350, img4.getIconWidth(), img4.getIconHeight());  // Set position and size
       c.add(iml4); 
       //Spinner
       sp.setBounds(200,60,50,40);
       c.add(sp);
       //RadioButton
       large.setBounds(170,102,80,40);
       large.setFont(fn);
       c.add(large);
       regular.setBounds(170,150,80,40);
       regular.setFont(fn);
       c.add(regular);
       small.setBounds(170,200,80,40);
       small.setFont(fn);
       c.add(small);
       //button
       b1.setBounds(20,290,100,40);
       c.add(b1);
       b2.setBounds(125,290,100,40);
       c.add(b2);
       b3.setBounds(230,290,100,40);
       c.add(b3);
       b1.addActionListener(this);//adding button with action listener for backend work
       b2.addActionListener(this);
       b3.addActionListener(this);
        //selecting text area
       dis1.setBounds(350,60,200,500);
       dis1.setFont(fn);
       dis2.setFont(fn);
       dis2.setBounds(550,60,200,500);
       c.add(dis1);
       c.add(dis2);
       //adding vat
       	cv.setBounds(250,230,90,40);
		cv.setFont(fn);
		c.add(cv);
    }
    @Override
    public void itemStateChanged(ItemEvent e){
        String b=(String)cmb.getSelectedItem();
        iml1.setVisible(false);
        if(b.equalsIgnoreCase("Burger")){
            iml1.setVisible(true);
        }
        else{
        iml1.setVisible(false);
    }
    //adding pizza
      String p=(String)cmb.getSelectedItem();
        iml2.setVisible(false);
        if(p.equalsIgnoreCase("Pizza")){
            iml2.setVisible(true);
        }
        else{
        iml2.setVisible(false);
    }
    //adding French Fry
      String fre=(String)cmb.getSelectedItem();
        iml3.setVisible(false);
        if(fre.equalsIgnoreCase("French Fry")){
            iml3.setVisible(true);
        }
        else{
        iml3.setVisible(false);
    }
    //adding cold drinks
      String Cd=(String)cmb.getSelectedItem();
        iml4.setVisible(false);
        if(Cd.equalsIgnoreCase("Cold Drinks")){
            iml4.setVisible(true);
        }
        else{
        iml4.setVisible(false);
    }
}
    @Override
    public void actionPerformed(ActionEvent e) {
        	if(e.getSource()==b1)
		{
			dis1.setText(null);
			dis2.setText(null);
			total=0;
            count=0; 
            flag=0;
		}
		if(e.getSource()==b3)
		{
			dis1.append("   -----"+"\n");
			dis2.append("   -----"+"\n");
			dis1.append("     Total = "+ "\n");
			dis2.append(" " +total+ "\n");
			if(cv.isSelected()) {
				total=total*1.05;
				dis1.append("   -----"+"\n");
				dis2.append("   -----"+"\n");
				dis1.append("     Total+Vat = "+ "\n");
				dis2.append(" " +total+ "\n");
			}
		}
        if(e.getSource()==b2){
            if(flag==0){
               // dis1.append("Foods\n");
                //dis2.append("Price\n");
                flag=1;
            }
            double price=0;
            count ++;
            String a=(String)cmb.getSelectedItem();
            if(a.equalsIgnoreCase("Burger")){
                price=pb;
            }
                  if(a.equalsIgnoreCase("Pizza")){
                price=pp;
            }
                  if(a.equalsIgnoreCase("French Fry")){
                price=pf;
            }
                  if(a.equalsIgnoreCase("Cold drinks")){
                price=pc;
            }
            int no=(int) sp.getValue();
			String size ="R";
			if(large.isSelected()){
				size="L";
				price=price*1.25;
			}
			if(small.isSelected()) {
				size="S";
				price=price*0.75;
				
			}
			total=total+price*no;
		dis1.append(" "+count+"." + " "+a+":"+" "+no+"x"+size+"\n");	
		dis2.append(" "+price*no+"\n");	
		}//end of add button 
        }
    }
public class FoodCornerProject{
    public static void main(String[] args) {
        mf a=new mf();
        a.setVisible(true);
        a.setResizable(false);
        a.setBounds(20,50,900,900);
        a.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        a.setTitle("Tondra Rahman");
}
}

