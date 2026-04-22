package BankManagementSystem;

import BankManagementSystem.dto.SignupDTO;

import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import javax.swing.*;
import java.util.Random;

public class Signup_Three extends JFrame implements ActionListener {
    
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    SignupDTO userSessionData; 

    Signup_Three(SignupDTO userSessionData) {
        this.userSessionData = userSessionData;
        
        setLayout(null);
        setSize(850, 980);
        setLocation(350, 10);
        setTitle("New Account Application Form:-Page 3");
        
        JLabel l1 = new JLabel("Page 3 : Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(300, 40, 400, 40);
        add(l1);
        
        JLabel type = new JLabel("Account Type:");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100, 120, 200, 40);
        add(type);
        
        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway", Font.BOLD, 16));
        r1.setBackground(Color.white);
        r1.setBounds(150, 180, 200, 40);
        add(r1);
        
        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway", Font.BOLD, 16));
        r2.setBackground(Color.white);
        r2.setBounds(350, 180, 250, 40);
        add(r2);
        
        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.BOLD, 16));
        r3.setBackground(Color.white);
        r3.setBounds(150, 220, 180, 40);
        add(r3);
        
        r4 = new JRadioButton("Zero Balance Account");
        r4.setFont(new Font("Raleway", Font.BOLD, 16));
        r4.setBackground(Color.white);
        r4.setBounds(350, 220, 300, 40);
        add(r4);
        
        ButtonGroup groupaccount = new ButtonGroup();
        groupaccount.add(r1);
        groupaccount.add(r2);
        groupaccount.add(r3);
        groupaccount.add(r4);
        
        JLabel card = new JLabel("Card Number        :");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100, 280, 300, 40);
        add(card);
        
        JLabel cardhint = new JLabel("(Your 16 digit card number)");
        cardhint.setFont(new Font("Arial", Font.ITALIC, 14));
        cardhint.setBounds(100, 320, 300, 20);
        add(cardhint);
        
        JLabel number = new JLabel("XXXX-XXXX-XXXX-"+userSessionData.formno.substring(2));
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(350, 280, 400, 40);
        add(number);
        
        JLabel pin = new JLabel("PIN Number         :");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100, 350, 300, 40);
        add(pin);
        
        JLabel pinhint = new JLabel("(Your 4 digit PIN number)");
        pinhint.setFont(new Font("Arial", Font.ITALIC, 14));
        pinhint.setBounds(100, 390, 300, 20);
        add(pinhint);
        
        JLabel pinno = new JLabel("XXXX");
        pinno.setFont(new Font("Raleway", Font.BOLD, 22));
        pinno.setBounds(350, 350, 400, 40);
        add(pinno);
        
        JLabel services = new JLabel("Services Required");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setBounds(100, 430, 300, 40);
        add(services);
        
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.white);
        c1.setFont(new Font("Raleway", Font.BOLD, 14));
        c1.setBounds(100, 470, 300, 30);
        add(c1);
        
        c2 = new JCheckBox("INTERNET BANKING");
        c2.setBackground(Color.white);
        c2.setFont(new Font("Raleway", Font.BOLD, 14));
        c2.setBounds(450, 470, 300, 30);
        add(c2);
        
        c3 = new JCheckBox("MOBILE BANKING");
        c3.setBackground(Color.white);
        c3.setFont(new Font("Raleway", Font.BOLD, 14));
        c3.setBounds(100, 500, 300, 30);
        add(c3);
        
        c4 = new JCheckBox("EMAIL & SMS");
        c4.setBackground(Color.white);
        c4.setFont(new Font("Raleway", Font.BOLD, 14));
        c4.setBounds(450, 500, 300, 30);
        add(c4);
        
        c5 = new JCheckBox("CHEQUE BOOK"); 
        c5.setBackground(Color.white);
        c5.setFont(new Font("Raleway", Font.BOLD, 14));
        c5.setBounds(100, 530, 300, 30);
        add(c5);
        
        c6 = new JCheckBox("E-STATEMENT");
        c6.setBackground(Color.white);
        c6.setFont(new Font("Raleway", Font.BOLD, 14));
        c6.setBounds(450, 530, 300, 30);
        add(c6);
        
        c7 = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge");
        c7.setBackground(Color.white);
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBounds(100, 600, 600, 14);
        add(c7);
        
        submit = new JButton("Submit");
        submit.setBackground(Color.cyan);
        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBounds(500, 640, 100, 30);
        submit.addActionListener(this);
        add(submit);
        
        cancel = new JButton("Cancel");
        cancel.setBackground(Color.cyan);
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setBounds(650, 640, 100, 30);
        cancel.addActionListener(this);
        add(cancel);
        
        getContentPane().setBackground(Color.white);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Signup_Three(new SignupDTO());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            
            if (!c7.isSelected()) {
                JOptionPane.showMessageDialog(null, "You must agree to the declaration to proceed.");
                return;
            }

            String accType = null;
            if (r1.isSelected()) accType = "Saving Account";
            else if (r2.isSelected()) accType = "Fixed Deposit Account";
            else if (r3.isSelected()) accType = "Current Account";
            else if (r4.isSelected()) accType = "Zero Balance Account";
            
            if (accType == null) {
                JOptionPane.showMessageDialog(null, "Please select an Account Type.");
                return;
            }

            Random random = new Random();
            String cardnumber = "5412" + userSessionData.formno + userSessionData.formno;
            String pinnumber = String.format("%04d", random.nextInt(10000)); 

            StringBuilder facility = new StringBuilder();
            if (c1.isSelected()) facility.append("ATM CARD, ");
            if (c2.isSelected()) facility.append("INTERNET BANKING, ");
            if (c3.isSelected()) facility.append("MOBILE BANKING, ");
            if (c4.isSelected()) facility.append("EMAIL & SMS, ");
            if (c5.isSelected()) facility.append("CHEQUE BOOK, ");
            if (c6.isSelected()) facility.append("E-STATEMENT, ");

            try {
                DBConnection con = new DBConnection();
                
                String query1 = "INSERT INTO signup VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt1 = con.c.prepareStatement(query1);
                pstmt1.setString(1, userSessionData.formno);
                pstmt1.setString(2, userSessionData.name);
                pstmt1.setString(3, userSessionData.fathername);
                pstmt1.setString(4, userSessionData.dob);
                pstmt1.setString(5, userSessionData.gender);
                pstmt1.setString(6, userSessionData.email);
                pstmt1.setString(7, userSessionData.marital);
                pstmt1.setString(8, userSessionData.address);
                pstmt1.setString(9, userSessionData.city);
                pstmt1.setString(10, userSessionData.pincode);
                pstmt1.setString(11, userSessionData.state);
                pstmt1.executeUpdate();
                pstmt1.close();

                String query2 = "INSERT INTO signuptwo VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt2 = con.c.prepareStatement(query2);
                pstmt2.setString(1, userSessionData.formno);
                pstmt2.setString(2, userSessionData.religion);
                pstmt2.setString(3, userSessionData.category);
                pstmt2.setString(4, userSessionData.income);
                pstmt2.setString(5, userSessionData.education);
                pstmt2.setString(6, userSessionData.occupation);
                pstmt2.setString(7, userSessionData.pan);
                pstmt2.setString(8, userSessionData.aadhar);
                pstmt2.setString(9, userSessionData.existingAccount);
                pstmt2.setString(10, userSessionData.seniorCitizen);
                pstmt2.executeUpdate();
                pstmt2.close();

                String query3 = "INSERT INTO signupthree VALUES(?, ?, ?, ?, ?)";
                PreparedStatement pstmt3 = con.c.prepareStatement(query3);
                pstmt3.setString(1, userSessionData.formno);
                pstmt3.setString(2, accType);
                pstmt3.setString(3, cardnumber);
                pstmt3.setString(4, pinnumber);
                pstmt3.setString(5, facility.toString());
                pstmt3.executeUpdate();
                pstmt3.close();

                String query4 = "INSERT INTO login VALUES(?, ?, ?)";
                PreparedStatement pstmt4 = con.c.prepareStatement(query4);
                pstmt4.setString(1, userSessionData.formno);
                pstmt4.setString(2, cardnumber);
                pstmt4.setString(3, pinnumber);
                pstmt4.executeUpdate();
                pstmt4.close();

                con.close();

                JOptionPane.showMessageDialog(null, "Account Created Successfully!\n\nCard Number: " + cardnumber + "\nPIN: " + pinnumber);
                
                dispose();
                new Login();
                
            } catch (Exception err) {
                JOptionPane.showMessageDialog(null, "Database Error. Unable to process account application.");
                err.printStackTrace();
            }
            
        } else if (e.getSource() == cancel) {
            dispose();
            new Login();
        }
    }
}