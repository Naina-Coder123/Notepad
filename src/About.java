
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class About extends JFrame implements ActionListener{
    JButton b1;
    About(){
        setBounds(400,100,600,500);
        setLayout(null);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("windows.png"));
        Image i2=i1.getImage().getScaledInstance(300, 60, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel headerIcon=new JLabel(i3);
        headerIcon.setBounds(70,40,400,80);
        add(headerIcon);
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("notes.png"));
        Image i5=i4.getImage().getScaledInstance(70, 70, Image.SCALE_DEFAULT);
        ImageIcon i6=new ImageIcon(i5);
        JLabel icon=new JLabel(i6);
      icon.setBounds(50,180,70,70);
        add(icon);

        JLabel l3 = new JLabel("<html>Made by Naina Mishra<br> Version 2025<br>2025 Naina. All rights reserved<br><br>Notepad is a word processing program, <br>which allows changing of text in a computer file.<br>Notepad is a simple text editor for basic text-editing program<br> which enables computer users to create documents. </html>");
        l3.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        l3.setBounds(150, 130, 500, 300);
        add(l3);
        
        b1 = new JButton("OK");
        b1.setBounds(580, 500, 80, 25);
        b1.addActionListener(this);
        add(b1);
    setVisible(true);

    }
      public void actionPerformed(ActionEvent ae){
        this.setVisible(false);
    }
    public static void main(String[] args) {
        new About();
    }

}
