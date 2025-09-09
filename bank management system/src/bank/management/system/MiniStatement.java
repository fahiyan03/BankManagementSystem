package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    MiniStatement(String pinnumber) {
        setTitle("MiniStatement");
        setLayout(null);

        JLabel bank = new JLabel("Sylhet Bank");
        bank.setBounds(150, 20, 200, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);

        JLabel balance = new JLabel();
        balance.setBounds(20, 400, 350, 20);
        add(balance);

        
        JTextArea mini = new JTextArea();
        mini.setEditable(false);
        JScrollPane scroll = new JScrollPane(mini);
        scroll.setBounds(20, 140, 350, 200);
        add(scroll);

        try {
            Conn conn = new Conn();

           
            ResultSet rs = conn.s.executeQuery("SELECT * FROM login WHERE pin = '" + pinnumber + "'");
            while (rs.next()) {
                String cardNo = rs.getString("cardnumber");
                card.setText("Card Number: " + cardNo.substring(0, 4) 
                            + "XXXXXXXX" + cardNo.substring(12));
            }

            
            double bal = 0;
            ResultSet rsBal = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");
            while (rsBal.next()) {
                if (rsBal.getString("type").equalsIgnoreCase("Deposit")) {
                    bal += Double.parseDouble(rsBal.getString("amount"));
                } else {
                    bal -= Double.parseDouble(rsBal.getString("amount"));
                }
            }
            balance.setText("Your Current Account Balance is BDT " + bal);

            
            ResultSet rsLast = conn.s.executeQuery(
                "SELECT * FROM ( SELECT * FROM bank WHERE pin = '" + pinnumber + "' ORDER BY date DESC LIMIT 5) AS t ORDER BY date ASC");
            while (rsLast.next()) {
                mini.append(rsLast.getString("date") + "   "
                          + rsLast.getString("type") + "   "
                          + rsLast.getString("amount") + "\n\n");
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        setSize(400, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String args[]) {
        new MiniStatement("");
    }
}
