package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Date;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Fastcash extends JFrame implements ActionListener {

    JButton b1, b2, b3, b4, b5, b6, cancel;
    String pin, card;

    Fastcash(String pin, String card) {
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

        JLabel text = new JLabel("Select Withdraw Amount");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.white);
        text.setFont(new Font("Raleway", Font.BOLD, 16));
        img.add(text);

        b1 = createButton("Rs.100", 180, 399);
        img.add(b1);
        b2 = createButton("Rs.500", 360, 399);
        img.add(b2);
        b3 = createButton("Rs.1000", 180, 432);
        img.add(b3);
        b4 = createButton("Rs.2000", 360, 432);
        img.add(b4);
        b5 = createButton("Rs.5000", 180, 463);
        img.add(b5);
        b6 = createButton("Rs.10000", 360, 463);
        img.add(b6);
        cancel = createButton("Cancel", 360, 495);
        img.add(cancel);

        setVisible(true);
    }

    private JButton createButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setBackground(Color.black);
        btn.setForeground(Color.white);
        btn.setBounds(x, y, 130, 28);
        btn.setFocusPainted(false);
        btn.addActionListener(this);
        return btn;
    }

    public static void main(String[] args) {
        new Fastcash("", "");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancel) {
            dispose();
            new Atm_Content(pin, card);
        } else {
            String amount = ((JButton) e.getSource()).getText().substring(3);
            
            try {
                DBConnection con = new DBConnection();
                String checkQuery = "SELECT * FROM bank WHERE cardno = ?";
                PreparedStatement pstmtCheck = con.c.prepareStatement(checkQuery);
                pstmtCheck.setString(1, card);
                ResultSet rs = pstmtCheck.executeQuery();
                
                int balance = 0;
                while (rs.next()) {
                    if (rs.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(rs.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                rs.close();
                pstmtCheck.close();
                
                if (balance < Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    con.close();
                    return;
                }
                
                Date date = new Date();
                String insertQuery = "INSERT INTO bank(cardno, date, type, amount) VALUES (?, ?, ?, ?)";
                PreparedStatement pstmtInsert = con.c.prepareStatement(insertQuery);
                pstmtInsert.setString(1, card);
                pstmtInsert.setString(2, date.toString());
                pstmtInsert.setString(3, "Withdrawal");
                pstmtInsert.setInt(4, Integer.parseInt(amount));
                
                pstmtInsert.executeUpdate();
                pstmtInsert.close();
                con.close();
                
                JOptionPane.showMessageDialog(null, "Rs " + amount + " Withdrawn Successfully");
                dispose();
                new Atm_Content(pin, card);
                
            } catch (Exception err) {
                JOptionPane.showMessageDialog(null, "Database Error. Transaction failed.");
                err.printStackTrace();
            }
        }
    }
}