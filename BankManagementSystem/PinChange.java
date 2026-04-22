package BankManagementSystem;

import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import javax.swing.*;

public class PinChange extends JFrame implements ActionListener {
    
    JButton change, cancel;
    JPasswordField newpin, re;
    String pin, card;
    
    PinChange(String pin, String card) {
        this.pin = pin;
        this.card = card;
        
        setLayout(null);
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 860, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 900, 860);
        add(img);
        
        JLabel text = new JLabel("Change Your PIN");
        text.setForeground(Color.white);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(270, 300, 400, 20);
        img.add(text);
        
        JLabel pintext = new JLabel("New PIN           :");
        pintext.setForeground(Color.white);
        pintext.setFont(new Font("System", Font.BOLD, 16));
        pintext.setBounds(160, 350, 400, 20);
        img.add(pintext);
        
        newpin = new JPasswordField();
        newpin.setBounds(300, 350, 190, 30);
        newpin.setBackground(Color.gray);
        newpin.setForeground(Color.white);
        newpin.setFont(new Font("Arial", Font.BOLD, 14));
        img.add(newpin);
        
        JLabel repin = new JLabel("Re-Enter PIN   :");
        repin.setForeground(Color.white);
        repin.setFont(new Font("System", Font.BOLD, 16));
        repin.setBounds(160, 400, 400, 20);
        img.add(repin);
        
        re = new JPasswordField();
        re.setBounds(300, 400, 190, 30);
        re.setBackground(Color.gray);
        re.setForeground(Color.white);
        re.setFont(new Font("Arial", Font.BOLD, 14));
        img.add(re);
        
        change = new JButton("Change");
        change.setBackground(Color.black);
        change.setForeground(Color.white);
        change.setFocusPainted(false);
        change.setBounds(340, 463, 150, 30);
        change.addActionListener(this);
        img.add(change);
        
        cancel = new JButton("Back");
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.setBounds(340, 495, 150, 28);
        cancel.setFocusPainted(false);
        cancel.addActionListener(this);
        img.add(cancel);
        
        setVisible(true);
    }

    public static void main(String[] args) {
        new PinChange("", "");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == change) {
            String newp = new String(newpin.getPassword());
            String repinText = new String(re.getPassword());
            
            if (newp.isEmpty() || repinText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields.");
                return;
            }
            
            if (!newp.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(null, "Enter a valid PIN consisting of exactly 4 digits.");
                return;
            }
            
            if (!newp.equals(repinText)) {
                JOptionPane.showMessageDialog(null, "PINs do not match!!!");
                return;
            }
            
            try {
                DBConnection con = new DBConnection();
                
                String query1 = "UPDATE login SET pinnumber = ? WHERE cardnumber = ?";
                String query2 = "UPDATE signupthree SET pinnumber = ? WHERE cardnumber = ?";
                
                PreparedStatement pstmt1 = con.c.prepareStatement(query1);
                pstmt1.setString(1, newp);
                pstmt1.setString(2, card);
                
                PreparedStatement pstmt2 = con.c.prepareStatement(query2);
                pstmt2.setString(1, newp);
                pstmt2.setString(2, card);
                
                pstmt1.executeUpdate();
                pstmt2.executeUpdate();
                
                JOptionPane.showMessageDialog(null, "PIN Changed Successfully");
                
                pstmt1.close();
                pstmt2.close();
                con.close();
                
                dispose(); 
                new Atm_Content(newp, card); 
                
            } catch (Exception err) {
                JOptionPane.showMessageDialog(null, "Database Error. Unable to change PIN.");
                err.printStackTrace();
            }
        } else {
            dispose();
            new Atm_Content(pin, card);
        }
    }
}