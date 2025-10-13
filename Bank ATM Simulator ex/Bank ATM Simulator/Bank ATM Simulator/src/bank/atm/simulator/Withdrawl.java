package bank.atm.simulator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.*;

public class Withdrawl extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    JTextField amount;
    JButton withdraw, back;
    String pinnumber;

    Withdrawl(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel Image = new JLabel(i3);
        Image.setBounds(0, 0, 900, 900);
        add(Image);

        JLabel text = new JLabel("Enter the Amount you want to Withdraw");
        text.setBounds(170, 300, 400, 20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        Image.add(text);

        amount = new JTextField();
        amount.setBounds(170, 350, 320, 25);
        amount.setFont(new Font("Runway", Font.BOLD, 22));
        Image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setFont(new Font("Railway", Font.BOLD, 14));
        withdraw.setBounds(355, 485, 150, 30);
        withdraw.addActionListener(this);
        Image.add(withdraw);

        back = new JButton("BACK");
        back.setFont(new Font("Railway", Font.BOLD, 14));
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        Image.add(back);

        setSize(900, 900);
        setLocation(300, 0);        
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String number = amount.getText();
            Date date = new Date();
            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please Enter the Amount you want to withdraw");
            } else {
                try {
                    Conn conn = new Conn();
                    int balance = 0;

                    // Fetch current balance from the database
                    ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");
                    while (rs.next()) {
                        String type = rs.getString("type");
                        int amount = Integer.parseInt(rs.getString("amount"));
                        if (type.equals("Deposit")) {
                            balance += amount;
                        } else {
                            balance -= amount;
                        }
                    }

                    int withdrawAmount = Integer.parseInt(number);
                    if (withdrawAmount > balance) {
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    } else {
                        String query = "insert into bank values('" + pinnumber + "', '" + date + "', 'Withdrawl', '" + withdrawAmount + "')";
                        conn.s.executeUpdate(query);
                        JOptionPane.showMessageDialog(null, "Rs " + number + " Withdrawn Successfully");
                        setVisible(false);
                        new Transactions(pinnumber).setVisible(true);
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Withdrawl("");
    }
}
