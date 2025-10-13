package bank.atm.simulator;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
//import java.awt.event.*;

public class MiniStatement extends JFrame{

    private static final long serialVersionUID = 1L;
    
    MiniStatement(String pinnumber) {
        setTitle("Mini Statement");
        
        setLayout(null);
        
        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 400, 220);
        add(mini);
        
        JLabel bank = new JLabel("SK SWIS BANK");
        bank.setBounds(150, 20, 150, 20);
        add(bank);
        
        JLabel sta = new JLabel("Your Account Statement");
        sta.setBounds(120, 50, 150, 20);
        add(sta);
        
        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);
        
        JLabel balance = new JLabel();
        balance.setBounds(20, 400, 300, 20);
        add(balance);
        
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pin = ('"+pinnumber+"')");
            while (rs.next()) {
                card.setText("Card Number: " + rs.getString("cardnumber").substring(0, 4) + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
            }
        } catch (Exception e) {
            System.out.print(e);
        }
        
        try {
            Conn conn = new Conn();
            int bal = 0;
            ResultSet rs = conn.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
            while (rs.next()) {
                mini.setText(mini.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("amount") + "<br><br><html>");
                if (rs.getString("type").equals("Deposit")) {
                        bal += Integer.parseInt(rs.getString("amount"));
                } else {
                    bal -= Integer.parseInt(rs.getString("amount"));
                }
            }
            balance.setText("Your Current Account Balance is Rs " + bal);
        } catch (Exception e) {
            System.out.println(e);
        }
        
        
        setSize(400, 600);
        setLocation(20, 20);  
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        
    }
    
    
    public static void main(String[] args){
        new MiniStatement(""); 
    }

}

