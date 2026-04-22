package BankManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Atm_Content extends JFrame implements ActionListener {

    JButton deposit, exit, balancenquiry, pinchange, ministatement, fastcash, withdrawal;
    String pin, card;

    Atm_Content(String pin, String card) {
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

        JLabel text = new JLabel("Please Select Your Transaction Type");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.white);
        text.setFont(new Font("Raleway", Font.BOLD, 16));
        img.add(text);

        deposit = createButton("Deposit", 180, 399);
        img.add(deposit);

        withdrawal = createButton("Cash Withdrawal", 360, 399); 
        img.add(withdrawal);

        fastcash = createButton("Fast Cash", 180, 432);
        img.add(fastcash);

        ministatement = createButton("Mini Statement", 360, 432);
        img.add(ministatement);

        pinchange = createButton("Pin Change", 180, 463);
        img.add(pinchange);

        balancenquiry = createButton("Balance Enquiry", 360, 463);
        img.add(balancenquiry);

        exit = createButton("Exit", 360, 495);
        img.add(exit);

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
        new Atm_Content("", "");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == exit) {
            System.exit(0);
        } else if (e.getSource() == deposit) {
            dispose(); 
            new Deposit(pin, card);
        } else if (e.getSource() == withdrawal) {
            dispose();
            new Withdrawl(pin, card); 
        } else if (e.getSource() == fastcash) {
            dispose();
            new Fastcash(pin, card);
        } else if (e.getSource() == pinchange) {
            dispose();
            new PinChange(pin, card);
        } else if (e.getSource() == balancenquiry) {
            dispose();
            new BalanceEnquiry(pin, card);
        } else if (e.getSource() == ministatement) {
            dispose();
            new MiniStatement(pin, card);
        }
    }
}