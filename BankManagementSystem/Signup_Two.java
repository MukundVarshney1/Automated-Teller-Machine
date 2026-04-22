package BankManagementSystem;

import BankManagementSystem.dto.SignupDTO;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Signup_Two extends JFrame implements ActionListener {

    JTextField pan, aadhar;
    JRadioButton syes, sno, eyes, eno;
    JComboBox<String> category, income, education, occupation, religion; 
    
    SignupDTO userSessionData; 
    
    Signup_Two(SignupDTO userSessionData) {
        this.userSessionData = userSessionData; 
        
        setLayout(null);
        setSize(850, 800);
        setLocation(350, 10);
        
        setTitle("New Account Application Form:-Page 2");
        
        JLabel additionalDetails = new JLabel("Page 2 : Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 18));
        additionalDetails.setBounds(320, 70, 400, 20);
        add(additionalDetails);
        
        JLabel Religion = new JLabel("Religion:");
        Religion.setFont(new Font("Raleway", Font.BOLD, 20));
        Religion.setBounds(120, 140, 200, 30);
        add(Religion);
        
        religion = new JComboBox<>(new String[] {"Hindu", "Muslim", "Sikh", "Christian", "Other"});
        religion.setBounds(300, 140, 400, 30);
        religion.setBackground(Color.white);
        add(religion);
        
        JLabel Category = new JLabel("Category:");
        Category.setFont(new Font("Raleway", Font.BOLD, 20));
        Category.setBounds(120, 190, 200, 30);
        add(Category);
        
        category = new JComboBox<>(new String[] {"General", "SC", "ST", "OBC", "Other"});
        category.setBounds(300, 190, 400, 30);
        category.setFont(new Font("Raleway", Font.BOLD, 14));
        category.setBackground(Color.white);
        add(category);
        
        JLabel Income = new JLabel("Income:");
        Income.setFont(new Font("Raleway", Font.BOLD, 20));
        Income.setBounds(120, 240, 200, 30);
        add(Income);
        
        income = new JComboBox<>(new String[] {"<100000", "<200000", "<250000", "<500000", "<800000", ">800000"});
        income.setBounds(300, 240, 400, 30);
        income.setFont(new Font("Raleway", Font.BOLD, 14));
        income.setBackground(Color.white);
        add(income);
        
        JLabel Qualification = new JLabel("Qualification:");
        Qualification.setFont(new Font("Raleway", Font.BOLD, 20));
        Qualification.setBounds(120, 290, 200, 30);
        add(Qualification);
        
        JLabel Highest = new JLabel("Highest:");
        Highest.setFont(new Font("System", Font.ITALIC, 15));
        Highest.setBounds(150, 310, 200, 20);
        add(Highest);
        
        education = new JComboBox<>(new String[] {"Non-Graduate", "Graduate", "Post-Graduate", "Other"});
        education.setFont(new Font("Raleway", Font.BOLD, 14));
        education.setBackground(Color.white);
        education.setBounds(300, 290, 400, 30);
        add(education);
        
        JLabel Occupation = new JLabel("Occupation:");
        Occupation.setFont(new Font("Raleway", Font.BOLD, 20));
        Occupation.setBounds(120, 340, 200, 30);
        add(Occupation);
        
        occupation = new JComboBox<>(new String[] {"Business", "Job", "Retired", "Other"});
        occupation.setFont(new Font("Raleway", Font.BOLD, 14));
        occupation.setBounds(300, 340, 400, 30);
        occupation.setBackground(Color.white);
        add(occupation);
        
        JLabel Pan = new JLabel("PAN Number:");
        Pan.setFont(new Font("Raleway", Font.BOLD, 20));
        Pan.setBounds(120, 390, 200, 30);
        add(Pan);
        
        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 390, 400, 30);
        add(pan);
        
        JLabel Aadhar = new JLabel("Aadhar Number:");
        Aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        Aadhar.setBounds(120, 440, 200, 30);
        add(Aadhar);
        
        aadhar = new JTextField();
        aadhar.setFont(new Font("Raleway", Font.BOLD, 14));
        aadhar.setBounds(300, 440, 400, 30);
        add(aadhar);
        
        JLabel state = new JLabel("Senior Citizen:");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(120, 490, 200, 30);
        add(state);
        
        syes = new JRadioButton("Yes");
        syes.setFont(new Font("Raleway", Font.BOLD, 14));
        syes.setBounds(400, 490, 100, 30);
        syes.setBackground(Color.white);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setFont(new Font("Raleway", Font.BOLD, 14));
        sno.setBounds(500, 490, 100, 30);
        sno.setBackground(Color.white);
        add(sno);
        
        ButtonGroup senior = new ButtonGroup();
        senior.add(syes);
        senior.add(sno);
        
        JLabel pincode = new JLabel("Existing Account:"); 
        pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        pincode.setBounds(120, 540, 400, 30);
        add(pincode);
        
        eyes = new JRadioButton("Yes");
        eyes.setFont(new Font("Raleway", Font.BOLD, 14));
        eyes.setBounds(400, 540, 100, 30);
        eyes.setBackground(Color.white);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setFont(new Font("Raleway", Font.BOLD, 14));
        eno.setBounds(500, 540, 100, 30);
        eno.setBackground(Color.white);
        add(eno);
        
        ButtonGroup exist = new ButtonGroup();
        exist.add(eyes);
        exist.add(eno);
        
        JButton next = new JButton("Next");
        next.setBackground(Color.cyan);
        next.setFont(new Font("Raleway", Font.BOLD, 14)); 
        next.setBounds(620, 650, 80, 30);
        add(next);
        next.addActionListener(this);
        
        getContentPane().setBackground(Color.white);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new Signup_Two(new SignupDTO());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (pan.getText().isEmpty() || aadhar.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all mandatory fields.");
            return;
        }

        userSessionData.religion = (String) religion.getSelectedItem();
        userSessionData.category = (String) category.getSelectedItem();
        userSessionData.income = (String) income.getSelectedItem();
        userSessionData.education = (String) education.getSelectedItem();
        userSessionData.occupation = (String) occupation.getSelectedItem();
        userSessionData.pan = pan.getText();
        userSessionData.aadhar = aadhar.getText();
        
        if (syes.isSelected()) userSessionData.seniorCitizen = "Yes";
        else userSessionData.seniorCitizen = "No";
        
        if (eyes.isSelected()) userSessionData.existingAccount = "Yes";
        else userSessionData.existingAccount = "No";
        
        dispose(); 
        new Signup_Three(userSessionData);
    }
}