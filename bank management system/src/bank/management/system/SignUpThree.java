
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class SignUpThree extends JFrame implements ActionListener{
    
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit, cancel;
    String formno;
    
    SignUpThree(String formno){
        setTitle("SIGNUP PAGE 3");
        
        this.formno = formno;
        setLayout(null);
        
        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setFont (new Font("Raleway", Font.BOLD, 28));
        l1.setBounds(290, 80,400,30);
        add(l1);
        
        JLabel type = new JLabel("Account Type");
        type.setFont (new Font("Raleway", Font.BOLD, 18));
        type.setBounds(100, 140,200,30);
        add(type);
        
        r1 = new JRadioButton("Savings Account");
        r1.setFont(new Font("Raleway", Font.BOLD, 15));
        r1.setBackground(Color.WHITE);
        r1.setBounds(120, 170,250,30);
        add(r1);
        
        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway", Font.BOLD, 15));
        r2.setBackground(Color.WHITE);
        r2.setBounds(400, 170,250,30);
        add(r2);
        
        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.BOLD, 15));
        r3.setBackground(Color.WHITE);
        r3.setBounds(120, 220,250,30);
        add(r3);
        
        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Raleway", Font.BOLD, 15));
        r4.setBackground(Color.WHITE);
        r4.setBounds(400, 220,250,30);
        add(r4);
        
        ButtonGroup grp_acc = new ButtonGroup();
        grp_acc.add(r1);
        grp_acc.add(r2);
        grp_acc.add(r3);
        grp_acc.add(r4);
        
        
        JLabel card = new JLabel("Card Number");
        card.setFont (new Font("Raleway", Font.BOLD, 18));
        card.setBounds(100, 270,200,30);
        add(card);
        
        JLabel nmbr = new JLabel("XXXX-XXXX-XXXX-4184");
        nmbr.setFont (new Font("Raleway", Font.BOLD, 18));
        nmbr.setBounds(330, 270,300,30);
        add(nmbr);
        
        JLabel card_detail = new JLabel("Your 16 Digit Card Number");
        card_detail.setFont (new Font("Raleway", Font.BOLD, 12));
        card_detail.setBounds(100, 290,200,30);
        add(card_detail);
        
        
        JLabel pin = new JLabel("PIN Number");
        pin.setFont (new Font("Raleway", Font.BOLD, 18));
        pin.setBounds(100, 330,200,30);
        add(pin);
        
        JLabel pn_nmbr = new JLabel("XXXX");
        pn_nmbr.setFont (new Font("Raleway", Font.BOLD, 18));
        pn_nmbr.setBounds(330, 330,300,30);
        add(pn_nmbr);
        
        JLabel pin_detail = new JLabel("Your 4 Digit Password");
        pin_detail.setFont (new Font("Raleway", Font.BOLD, 12));
        pin_detail.setBounds(100, 350,200,30);
        add(pin_detail);
        
        
        JLabel services = new JLabel("Services Required:");
        services.setFont (new Font("Raleway", Font.BOLD, 18));
        services.setBounds(100, 400,200,30);
        add(services);
        
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.WHITE);
        c1.setFont (new Font("Raleway", Font.BOLD, 15));
        c1.setBounds(100,430,200,30);
        add(c1);
        
        
        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setFont (new Font("Raleway", Font.BOLD, 15));
        c2.setBounds(350,430,200,30);
        add(c2);
        
        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setFont (new Font("Raleway", Font.BOLD, 15));
        c3.setBounds(100,470,200,30);
        add(c3);
        
        
        c4 = new JCheckBox("Email & SMS alerts");
        c4.setBackground(Color.WHITE);
        c4.setFont (new Font("Raleway", Font.BOLD, 15));
        c4.setBounds(350,470,200,30);
        add(c4);
        
        
        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setFont (new Font("Raleway", Font.BOLD, 15));
        c5.setBounds(100,510,200,30);
        add(c5);
        
        c6 = new JCheckBox("E-Statement");
        c6.setBackground(Color.WHITE);
        c6.setFont (new Font("Raleway", Font.BOLD, 15));
        c6.setBounds(350,510,200,30);
        add(c6);
        
        c7 = new JCheckBox("I hereby declares that above entered details are correct to the best of my knowledge");
        c7.setBackground(Color.WHITE);
        c7.setFont (new Font("Raleway", Font.BOLD, 12));
        c7.setBounds(100,600,600,30);
        add(c7);
        
        
        submit = new JButton ("Submit");
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setFont (new Font("Raleway", Font.BOLD, 15));
        submit.setBounds(250,650,100,30);
        submit.addActionListener(this);
        add(submit);
        
        
        cancel = new JButton ("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setFont (new Font("Raleway", Font.BOLD, 15));
        cancel.setBounds(420,650,100,30);
        cancel.addActionListener(this);
        add(cancel);
        
        
        
        getContentPane().setBackground(Color.WHITE); // puro box er color change korar jonno
        setSize(850,800);
        setLocationRelativeTo(null);
        setVisible (true);
    }
    
    @Override
     public void actionPerformed (ActionEvent ae){
         if (ae.getSource()== submit){
             String accountType = null;
             if(r1.isSelected()){
                 accountType = "Savings Account";
            }else if (r2.isSelected()){
                 accountType = "Fixed Deposit Account"; 
            }
            else if (r3.isSelected()){
                 accountType = "Current Account"; 
            }
            else if (r4.isSelected()){
                 accountType = "Recurring Deposit Account"; 
            }
            
             
             Random random = new Random();
             //card no
             String cardnumber = ""+ Math.abs((random.nextLong() %90000000L)+ 5040936000000000L);  
// 5040936000000000L= starting same rakhar jonno  //%90000000L = auto generate hobe
//""+   = string k long bananor jonno
             
             String pinnumber = ""+ Math.abs((random.nextLong() %9000L)+ 1000L); 
             
             String facility = "";
             if (c1.isSelected()){
                 facility = facility + "ATM Card";
             }
             else if (c2.isSelected()){
                 facility = facility + "Internet Banking";
             }
             else if (c3.isSelected()){
                 facility = facility + "Mobile Banking";
             }
             else if (c4.isSelected()){
                 facility = facility + "Email & SMS alerts";
             }
             else if (c5.isSelected()){
                 facility = facility + "Cheque Book";
             }
             else if (c6.isSelected()){
                 facility = facility + "E-Statement";
             }
             
             try {
                 if (accountType == null){
                     JOptionPane.showMessageDialog(this, "Account Type is Required");
                     return;
                 }
                 if (!c7.isSelected()){
                     JOptionPane.showMessageDialog(this, "Please confirm the declaration to proceed.");
                    return;
                 }
                 else {
                     Conn conn = new Conn();
                     String query1 = "insert into signupthree values('"+formno+"','"+accountType+"','"+cardnumber+"','"+pinnumber+"','"+facility+"')";
                     String query2 = "insert into login values('"+formno+"','"+cardnumber+"','"+pinnumber+"')";
                     conn.s.executeUpdate(query1);
                     conn.s.executeUpdate(query2);
                     
                     JOptionPane.showMessageDialog(null, "Card Number: "+ cardnumber + "\n Pin: "+pinnumber);
                     
                     setVisible(false);
                     new Deposit(pinnumber).setVisible(false);
                 }
             } catch (Exception e){
                 System.out.println(e);
             }
         }
         else if(ae.getSource()== cancel){
             setVisible(false);
             new Login().setVisible(true);
         }
     }
    public static void main(String[]args){
        new SignUpThree("");
    }
}
