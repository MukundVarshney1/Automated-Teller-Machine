package BankManagementSystem;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JButton login, clear, signup;
    JTextField cardText;
    JPasswordField pinText;

    Login() {
        setTitle("Automated Teller Machine");
        setLayout(null);
        setLocation(350, 200);
        setSize(800, 480);
        getContentPane().setBackground(Color.white);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
		Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);
		JLabel label=new JLabel(i3);
		label.setBounds(100, 10, 100, 100);
		add(label);
        
        JLabel text = new JLabel("Welcome To ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(230, 45, 400, 40);
        add(text);

        JLabel cardno = new JLabel("Card No:");
        cardno.setFont(new Font("Raleway", Font.BOLD, 28));
        cardno.setBounds(120, 150, 150, 30);
        add(cardno);

        cardText = new JTextField();
        cardText.setBounds(300, 150, 250, 30);
        add(cardText);

        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setBounds(120, 220, 400, 30);
        add(pin);

        pinText = new JPasswordField();
        pinText.setBounds(300, 220, 250, 30);
        add(pinText);

        login = new JButton("SIGN IN");
        login.setBounds(300, 300, 110, 30);
        login.setBackground(Color.CYAN);
        login.addActionListener(this);
        add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(440, 300, 110, 30);
        clear.setBackground(Color.CYAN);
        clear.addActionListener(this);
        add(clear);

        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 250, 30);
        signup.setBackground(Color.CYAN);
        signup.addActionListener(this);
        add(signup);

        setVisible(true); 
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clear) {
            cardText.setText("");
            pinText.setText("");
        } else if (e.getSource() == login) {
            try {
                DBConnection con = new DBConnection();
                String query = "SELECT * FROM login WHERE cardnumber = ? AND pinnumber = ?";
                PreparedStatement pstmt = con.c.prepareStatement(query);
                pstmt.setString(1, cardText.getText());
                pstmt.setString(2, new String(pinText.getPassword()));
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    dispose();
                    new Atm_Content(new String(pinText.getPassword()), cardText.getText());
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect Credentials");
                }
                con.close();
            } catch (Exception err) { err.printStackTrace(); }
        } else if (e.getSource() == signup) {
            dispose();
            new Signup_One();
        }
    }
    public static void main(String[] args) { new Login(); }
}