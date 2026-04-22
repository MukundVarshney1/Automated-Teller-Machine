package BankManagementSystem;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import javax.swing.*;

public class Withdrawl extends JFrame implements ActionListener {

    JTextField amount;
    JButton withdraw, back;
    String pin, card;
    
    Withdrawl(String pin, String card) {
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
        
        JLabel text = new JLabel("Enter the Amount you want to Withdraw");
        text.setForeground(Color.white);
        text.setFont(new Font("System", Font.BOLD, 16));
        text.setBounds(185, 300, 400, 20);
        img.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBackground(Color.gray);
        amount.setForeground(Color.white);
        amount.setBounds(170, 350, 320, 25);
        img.add(amount);
        
        withdraw = new JButton("Withdraw");
        withdraw.setBackground(Color.black);
        withdraw.setForeground(Color.white);
        withdraw.setFocusPainted(false);
        withdraw.setBounds(355, 463, 150, 30);
        withdraw.addActionListener(this);
        img.add(withdraw);
        
        back = new JButton("Back");
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.setBounds(355, 495, 150, 28);
        back.setFocusPainted(false);
        back.addActionListener(this);
        img.add(back);
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Withdrawl("", "");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == withdraw) {
            String withdrawAmount = amount.getText();
            Date date = new Date();
            
            if (withdrawAmount.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw.");
                return;
            }
            
            int parsedAmount = 0;
            try {
                parsedAmount = Integer.parseInt(withdrawAmount);
                if (parsedAmount <= 0) {
                    JOptionPane.showMessageDialog(null, "Please enter an amount greater than zero.");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter numbers only.");
                return;
            }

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
                
                if (balance < parsedAmount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    con.close();
                    return;
                }
                
                String insertQuery = "INSERT INTO bank(cardno, date, type, amount) VALUES (?, ?, ?, ?)";
                PreparedStatement pstmtInsert = con.c.prepareStatement(insertQuery);
                pstmtInsert.setString(1, card);
                pstmtInsert.setString(2, date.toString());
                pstmtInsert.setString(3, "Withdrawal"); 
                pstmtInsert.setInt(4, parsedAmount);
                
                pstmtInsert.executeUpdate();
                pstmtInsert.close();
                con.close();
                
                JOptionPane.showMessageDialog(null, "Rs " + withdrawAmount + " Withdrawn Successfully");
                
                dispose(); 
                new Atm_Content(pin, card);
                
            } catch (Exception err) {
                JOptionPane.showMessageDialog(null, "Database Error. Transaction failed.");
                err.printStackTrace();
            }
            
        } else if (e.getSource() == back) {
            dispose();
            new Atm_Content(pin, card);
        }
    }
}