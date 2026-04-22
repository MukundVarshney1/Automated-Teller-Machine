package BankManagementSystem;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class MiniStatement extends JFrame implements ActionListener {
    
    JButton cancel;
    String pin, card;
    
    MiniStatement(String pin, String card) {
        this.pin = pin;
        this.card = card;
        
        setLayout(null);
        setSize(900, 900);
        setLocation(300, 0);
        setTitle("Mini Statement");
        setUndecorated(true);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 860, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 900, 860);
        add(img);
        
        JLabel total = new JLabel("Your Mini Statement");
        total.setFont(new Font("Raleway", Font.BOLD, 16));
        total.setForeground(Color.white);
        total.setBounds(250, 280, 400, 30);
        img.add(total);
        
        JTextArea area = new JTextArea();
        area.setBounds(170, 340, 350, 150);
        area.setForeground(Color.white);
        area.setBackground(Color.black);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 10)); 
        img.add(area);

        try {
            DBConnection con = new DBConnection();
            String query = "SELECT date, type, amount FROM bank WHERE cardno = ? ORDER BY id DESC LIMIT 8";
            PreparedStatement pstmt = con.c.prepareStatement(query); 
            pstmt.setString(1, card);

            ResultSet rs = pstmt.executeQuery();

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-25s %-12s %10s\n", "DATE", "TYPE", "AMOUNT"));
            sb.append("------------------------------------------------------------\n");

            while (rs.next()) {
                sb.append(String.format(
                    "%-25s %-13s %10s%n",
                    rs.getString("date").substring(4,16),
                    rs.getString("type"),
                    rs.getString("amount")
                ));
            }
            area.setText(sb.toString());

            rs.close();
            pstmt.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading statement. Please try again later.");
            e.printStackTrace();
        }
        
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
        new MiniStatement("", "");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        dispose(); 
        new Atm_Content(pin, card);
    }
}