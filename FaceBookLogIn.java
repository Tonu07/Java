package suzclass29;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Container;
class log extends JFrame implements ActionListener{
Container c;
JTextField ll=new JTextField();
JLabel l1=new JLabel();
JLabel l2=new JLabel();
Font f=new Font("Arial",Font.BOLD,20);
JPasswordField p=new JPasswordField();
JButton b1=new JButton("submit");
JButton b2=new JButton("Close");
JLabel lm=new JLabel("Facebook");
    String ls="Tondra";//ekta login
    String pas="math";//ekta password
log(){
c=this.getContentPane();
c.setLayout(null);
Color color=new Color(195, 219, 210);
c.setBackground(color);
ll.setBounds(200,100,250,50);
c.add(ll);
l1.setBounds(120,100,70,50);
l1.setText("Log in");
l1.setFont(f);
c.add(l1);
l2.setText("PassWord");
l2.setBounds(80,200,150,50);
l2.setFont(f);
c.add(l2);
p.setBounds(200,200,250,50);
c.add(p);
b1.setFont(f);
b1.setBounds(100,400,100,50);
c.add(b1);
b2.setFont(f);
b2.setBounds(250,400,100,50);
c.add(b2);
b1.addActionListener(this);
b2.addActionListener(this);
lm.setBounds(250,10,250,50);
lm.setFont(f);
c.add(lm);
}
@Override
public void actionPerformed(ActionEvent e) {
    if(e.getSource()==b1){
        String a=ll.getText();
        String b=new String (p.getPassword());
        if(a.equals(ls)){
            if(b.equals(pas)){
            lm.setText("User Valid\n");
            JOptionPane.showMessageDialog(this,"log in","Successfull",JOptionPane.INFORMATION_MESSAGE); 
        }
    else{
         lm.setText("Invalid password");
          JOptionPane.showMessageDialog(this,"log in","Invalid",JOptionPane.INFORMATION_MESSAGE); 
    }
}
    else{
        JOptionPane.showMessageDialog(this, "Wrong user name", "Log in", JOptionPane.INFORMATION_MESSAGE);
    }

}
if(e.getSource()==b2){
    ll.setText(null);
    p.setText(null);
}
}
}
public class FaceBookLogIn {
    public static void main(String[] args) {
        log l=new log();
        l.setVisible(true);
        l.setBounds(20,20,600,600);
        l.setTitle("Login Form");
        l.setResizable(false);
        l.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
}