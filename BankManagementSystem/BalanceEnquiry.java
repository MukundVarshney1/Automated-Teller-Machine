package BankManagementSystem;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class BalanceEnquiry extends JFrame implements ActionListener {
    
    JButton cancel;
    String pin, card;
    
    BalanceEnquiry(String pin, String card) {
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
        
        int balance = 0;
        
        try {
            DBConnection con = new DBConnection();
            String query = "SELECT * FROM bank WHERE cardno = ?";
            PreparedStatement pstmt = con.c.prepareStatement(query);
            pstmt.setString(1, card);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            rs.close();
            pstmt.close();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Database Error: Unable to fetch balance.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace(); 
        }
        
        JLabel total = new JLabel("Your Account Balance is : Rs " + balance);
        total.setFont(new Font("Raleway", Font.BOLD, 16));
        total.setForeground(Color.white);
        total.setBounds(170, 300, 400, 30);
        img.add(total);
        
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
        new BalanceEnquiry("", "");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        dispose(); 
        new Atm_Content(pin, card);
    }
}