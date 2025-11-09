package suzclass29;
import java.io.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

import java.awt.Color;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class BT extends JFrame implements ActionListener{
 Container c_081;
JButton driver_081=new JButton("Driver");
//seat A
JButton A1_081=new JButton("A1");
JButton A2_081=new JButton("A2");
JButton A3_081=new JButton("A3");
//B
JButton B1_081=new JButton("B1");
JButton B2_081=new JButton("B2");
JButton B3_081=new JButton("B3");
//c
JButton C1_081=new JButton("C1");
JButton C2_081=new JButton("C2");
JButton C3_081=new JButton("C3");
//D
JButton D1_081=new JButton("D1");
JButton D2_081=new JButton("D2");
JButton D3_081=new JButton("D3");
//E
JButton E1_081=new JButton("E1");
JButton E2_081=new JButton("E2");
JButton E3_081=new JButton("E3");
//F
JButton F1_081=new JButton("F1");
JButton F2_081=new JButton("F2");
JButton F3_081=new JButton("F3");
//G
JButton G1_081=new JButton("G1");
JButton G2_081=new JButton("G2");
JButton G3_081=new JButton("G3");
//H
JButton H1_081=new JButton("H1");
JButton H2_081=new JButton("H2");
JButton H3_081=new JButton("H3");
//Button Array
   JButton[] Button_081={driver_081,A1_081,A2_081,A3_081,B1_081,B2_081,B3_081,
    C1_081,C2_081,C3_081,D1_081,D2_081,D3_081,E1_081,E2_081,E3_081,F1_081,
    F2_081,F3_081,G1_081,G2_081,G3_081,H1_081,H2_081,H3_081};
//textField
JTextField t_081=new JTextField("Seat Plan Before Selection");
Font f_081=new Font("Arial",Font.BOLD,20);
JButton confirm_081=new JButton("Confirm");
public BT(){
    confirm_081.addActionListener(this);
for(int i=0;i<Button_081.length;i++){
    Button_081[i].setBackground(Color.WHITE);
    Button_081[i].addActionListener(this);
}
c_081=this.getContentPane();
c_081.setLayout(null);
driver_081.setBounds(450,20,100,40);
c_081.add(driver_081);
A1_081.setBounds(20,70,100,40);
c_081.add(A1_081);
A2_081.setBounds(350,70,100,40);
c_081.add(A2_081);
A3_081.setBounds(455,70,100,40);
c_081.add(A3_081);
//B
B1_081.setBounds(20,120,100,40);
c_081.add(B1_081);
B2_081.setBounds(350,120,100,40);
c_081.add(B2_081);
B3_081.setBounds(455,120,100,40);
c_081.add(B3_081);
//C
C1_081.setBounds(20,170,100,40);
c_081.add(C1_081);
C2_081.setBounds(350,170,100,40);
c_081.add(C2_081);
C3_081.setBounds(455,170,100,40);
c_081.add(C3_081);
//D
D1_081.setBounds(20,220,100,40);
c_081.add(D1_081);
D2_081.setBounds(350,220,100,40);
c_081.add(D2_081);
D3_081.setBounds(455,220,100,40);
c_081.add(D3_081);
//E
E1_081.setBounds(20,270,100,40);
c_081.add(E1_081);
E2_081.setBounds(350,270,100,40);
c_081.add(E2_081);
E3_081.setBounds(455,270,100,40);
c_081.add(E3_081);
//F
F1_081.setBounds(20,320,100,40);
c_081.add(F1_081);
F2_081.setBounds(350,320,100,40);
c_081.add(F2_081);
F3_081.setBounds(455,320,100,40);
c_081.add(F3_081);
//G
G1_081.setBounds(20,370,100,40);
c_081.add(G1_081);
G2_081.setBounds(350,370,100,40);
c_081.add(G2_081);
G3_081.setBounds(455,370,100,40);
c_081.add(G3_081);
//H
H1_081.setBounds(20,420,100,40);
c_081.add(H1_081);
H2_081.setBounds(350,420,100,40);
c_081.add(H2_081);
H3_081.setBounds(455,420,100,40);
c_081.add(H3_081);
t_081.setBounds(300,470,270,40);
t_081.setFont(f_081);
c_081.add(t_081);
confirm_081.setBounds(100,470,150,40);
confirm_081.setFont(f_081);
c_081.add(confirm_081);
}
@Override
public void actionPerformed(ActionEvent e){
    if(e.getSource()==confirm_081){
    for(int i=1;i<Button_081.length;i++){
        if(Button_081[i].getBackground()==Color.GREEN)
Button_081[i].setBackground(Color.GRAY);
 }
 t_081.setText("seat Confirmed");
    try{
            saveSeatsToFile();
        } 
        catch(IOException ex){
            t_081.setText("Error saving file: "+ ex.getMessage());
        }
    }
else{
    for(int i=1;i<Button_081.length;i++){
        if(e.getSource()==Button_081[i]&&Button_081[i].getBackground()==Color.WHITE){
            Button_081[i].setBackground(Color.GREEN);
            t_081.setText("Selected "+Button_081[i].getText());
        }
         else if(e.getSource()==Button_081[i]&&Button_081[i].getBackground()==Color.GREEN){
            Button_081[i].setBackground(Color.WHITE);
            t_081.setText("Deselected "+Button_081[i].getText());
        }
    }
}
}

public void saveSeatsToFile() throws IOException {
String filePath = "C:\\Users\\HP\\Documents\\ShuSir Project\\BasTicket.txt";
    BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
    for (int i=1;i<Button_081.length;i++) {
        if (Button_081[i].getBackground()==Color.GRAY){ 
            writer.write(Button_081[i].getText());
            writer.newLine();
        }
    }
    writer.close();
}
}
public class BasTicketProject{
    public static void main(String[] args) {
            BT a=new BT();
        a.setVisible(true);
        a.setBounds(20,20,600,600);
        a.setResizable(false);
        a.setTitle("Bus Ticket");
        a.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    }