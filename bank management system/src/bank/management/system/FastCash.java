package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class FastCash extends JFrame implements ActionListener {

    JButton BDT_100, BDT_500, BDT_1000, BDT_2000, BDT_5000, BDT_10000, exit;
    String pinnumber;

    FastCash(String pinnumber) {
        this.pinnumber = pinnumber;
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("SELECT WITHDRAWL AMOUNT");
        text.setBounds(215, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        BDT_100 = new JButton("BDT 100");
        BDT_100.setBounds(170, 415, 150, 30);
        BDT_100.addActionListener(this);
        image.add(BDT_100);

        BDT_500 = new JButton("BDT 500");
        BDT_500.setBounds(355, 415, 150, 30);
        BDT_500.addActionListener(this);
        image.add(BDT_500);

        BDT_1000 = new JButton("BDT 1000");
        BDT_1000.setBounds(170, 450, 150, 30);
        BDT_1000.addActionListener(this);
        image.add(BDT_1000);

        BDT_2000 = new JButton("BDT 2000");
        BDT_2000.setBounds(355, 450, 150, 30);
        BDT_2000.addActionListener(this);
        image.add(BDT_2000);

        BDT_5000 = new JButton("BDT 5000");
        BDT_5000.setBounds(170, 485, 150, 30);
        BDT_5000.addActionListener(this);
        image.add(BDT_5000);

        BDT_10000 = new JButton("BDT 10000");
        BDT_10000.setBounds(355, 485, 150, 30);
        BDT_10000.addActionListener(this);
        image.add(BDT_10000);

        exit = new JButton("BACK");
        exit.setBounds(355, 520, 150, 30);
        exit.addActionListener(this);
        image.add(exit);

        setSize(900, 900);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == exit) {
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        } else {
            // Fix: parse button amount correctly
            String amountStr = ((JButton) ae.getSource()).getText().replaceAll("[^0-9]", "");
            int withdrawAmount = Integer.parseInt(amountStr);

            Conn c = new Conn();
            try {
                // Calculate current balance
                int balance = 0;
                ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");
                while (rs.next()) {
                    if (rs.getString("type").equalsIgnoreCase("Deposit")) {
                        balance += (int) Double.parseDouble(rs.getString("amount"));
                    } else {
                        balance -= (int) Double.parseDouble(rs.getString("amount"));
                    }
                }

                if (balance < withdrawAmount) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                // Insert withdrawal using PreparedStatement
                String query = "INSERT INTO bank(pin, date, type, amount) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = c.c.prepareStatement(query);
                ps.setString(1, pinnumber);
                String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                ps.setString(2, date);
                ps.setString(3, "Withdrawl");
                ps.setInt(4, withdrawAmount);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "BDT " + withdrawAmount + " Debited Successfully");

                setVisible(false);
                new Transaction(pinnumber).setVisible(true);

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String args[]) {
        new FastCash("");
    }
}
