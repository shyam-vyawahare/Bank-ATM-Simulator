package bank.atm.simulator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Deposit extends JFrame implements ActionListener{

    private static final long serialVersionUID = 1L;
    JTextField amount;
    JButton deposit, back;
    String pinnumber;
    
    Deposit(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel Image = new JLabel(i3);
        Image.setBounds(0, 0, 900, 900);
        add(Image);
        
        JLabel text = new JLabel("Enter the Amount you want to deposit");
        text.setBounds(170, 300, 400, 20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        Image.add(text);
        
        amount = new JTextField();
        amount.setBounds(170, 350, 320, 25);
        amount.setFont(new Font("Runway", Font.BOLD, 22));
        Image.add(amount);
        
        deposit = new JButton("Deposit");
        deposit.setFont(new Font("Railway", Font.BOLD, 14));
        deposit.setBounds(355, 485, 150, 30);
        deposit.addActionListener(this);
        Image.add(deposit);
        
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
        if (ae.getSource() == deposit) {
            String number = amount.getText();
            Date date = new Date();
            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please Enter the Amount you want to Deposit");
            } else {
                try {
                    Conn conn = new Conn();
                    String qurey = "insert into bank values('"+pinnumber+"', '"+date+"', 'Deposit', '"+number+"')";
                    conn.s.executeUpdate(qurey);
                    JOptionPane.showMessageDialog(null, "Rs "+number+" Deposited Successfully");
                    new Transactions(pinnumber).setVisible(true);
                } catch(Exception e) {
                    System.out.println(e);
                }
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
    
    }
    
    public static void main(String[] args){
        new Deposit("");
    }

    
}
