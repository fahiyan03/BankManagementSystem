
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.text.SimpleDateFormat;           // For formatting date
import java.sql.PreparedStatement;           // For SQL PreparedStatement
import java.sql.ResultSet;

public class Withdrawl extends JFrame implements ActionListener{
    
    JTextField amount;
    JButton withdraw, back;
    String pinnumber;
    
    Withdrawl(String pinnumber){
        this.pinnumber = pinnumber;
        
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setBounds(170,300,400,20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);
        
        amount = new JTextField();
        amount.setFont(new Font("Raleway",Font.BOLD,22));
        amount.setBounds(170,350,320,25);
        image.add(amount);
        
        withdraw = new JButton ("Withdraw");
        withdraw.setBounds(355,485,150,30);
        withdraw.addActionListener(this);
        image.add(withdraw);
                
        back = new JButton ("Back");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);
                
                
        setSize(900,900);
        setLocationRelativeTo(null);        
        setUndecorated(true);
        setVisible (true);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == withdraw) {
            String number = amount.getText().trim();

            if (number.equals("")) {
                JOptionPane.showMessageDialog(null, "Please enter the amount you want to withdraw");
                return;
            }

            try {
                double amt = Double.parseDouble(number);
                if (amt <= 0) {
                    JOptionPane.showMessageDialog(null, "Enter a positive amount.");
                    return;
                }

                // Check current balance
                Conn conn = new Conn();
                double balance = 0;
                ResultSet rs = conn.s.executeQuery("SELECT * FROM bank WHERE pin = '" + pinnumber + "'");
                while (rs.next()) {
                    String type = rs.getString("type");
                    double a = rs.getDouble("amount");
                    if (type.equalsIgnoreCase("deposit")) {
                        balance += a;
                    } else {
                        balance -= a;
                    }
                }

                if (amt > balance) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance. Your current balance is BDT " + balance);
                    return; // stop withdrawal
                }

                Date date = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String formattedDate = sdf.format(date);

                String query = "INSERT INTO bank(pin, date, type, amount) VALUES (?, ?, ?, ?)";
                PreparedStatement pst = conn.c.prepareStatement(query);
                pst.setString(1, pinnumber);
                pst.setString(2, formattedDate);
                pst.setString(3, "withdrawl");
                pst.setDouble(4, amt);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(null, "BDT " + amt + " withdraw Successfully");
                setVisible(false);
                new Transaction(pinnumber).setVisible(true);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid amount. Please enter numbers only.");
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Transaction(pinnumber).setVisible(true);
        }
    }
   
    public static void main (String args[]){
        new Withdrawl("");
    }
}
