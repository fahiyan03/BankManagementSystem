
package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;  // librarir moddhe akta calendar file open kore nisi.
import java.awt.event.*;

public class SignUpOne extends JFrame implements ActionListener{
    long random;
    JTextField nametex,fathertex, emailtex, addresstex,citytex, Districttex, Postalcodetex;
    JDateChooser dobchooser;
    JButton next;
    JRadioButton male, female, other,married,Single;
    SignUpOne(){
        setTitle("SIGNUP PAGE 1");
        setLayout(null); // setlayout null hole setbounds kaj kore, nahole kore na
        
        Random ran = new Random();
        random = Math.abs((ran.nextLong()%9000L)+ 1000L);
        
        JLabel formno = new JLabel ("Application Form No. "+ random, JLabel.CENTER);
        formno.setFont(new Font("Raleway", Font.BOLD, 28));
        formno.setBounds(140, 20,600,40);
        add(formno);
        
        JLabel personDetails = new JLabel ("Page 1: Personal Details");
        personDetails.setFont(new Font("Raleway", Font.BOLD, 20));
        personDetails.setBounds(290, 80,400,30);
        add(personDetails);
        
        JLabel name = new JLabel ("Name:");
        name.setFont(new Font("Raleway", Font.BOLD, 18));
        name.setBounds(100, 140,100,30);
        add(name);
        
        nametex = new JTextField();
        nametex.setFont(new Font("Raleway", Font.BOLD, 14));
        nametex.setBounds(300, 140,400,30);
        add(nametex);
        
        
        JLabel fathername = new JLabel ("Father's Name:");
        fathername.setFont(new Font("Raleway", Font.BOLD, 18));
        fathername.setBounds(100, 180,200,30);
        add(fathername);
        
        fathertex = new JTextField();
        fathertex.setFont(new Font("Raleway", Font.BOLD, 14));
        fathertex.setBounds(300, 180,400,30);
        add(fathertex);
        
        JLabel dob = new JLabel ("Date of Birth:");
        dob.setFont(new Font("Raleway", Font.BOLD, 18));
        dob.setBounds(100, 220,200,30);
        add(dob);
        
        dobchooser = new JDateChooser();
        dobchooser.setBounds(300, 220,400,30);
        add(dobchooser);
        
        JLabel gender = new JLabel ("Gender:");
        gender.setFont(new Font("Raleway", Font.BOLD, 18));
        gender.setBounds(100, 260,200,30);
        add(gender);
        //male or female button
        male = new JRadioButton("Male");
        male.setBounds(300, 260,70,30);
        add(male);
        
        female = new JRadioButton("Female");
        female.setBounds(380, 260,80,30);
        add(female);
        
        other = new JRadioButton("Other");
        other.setBounds(470, 260,60,30);
        add(other);
        //akhn porjonto aksathe male female & other sob e aksathe select kora jay, group kore jkono akta select er option ante hobe
        ButtonGroup gendergroup = new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
        gendergroup.add(other);
        
        
        JLabel email = new JLabel ("Email:");
        email.setFont(new Font("Raleway", Font.BOLD, 18));
        email.setBounds(100, 300,200,30);
        add(email);
        
        emailtex = new JTextField();
        emailtex.setFont(new Font("Raleway", Font.BOLD, 14));
        emailtex.setBounds(300, 300,400,30);
        add(emailtex);
        
        JLabel mritl = new JLabel ("Marital Status:");
        mritl.setFont(new Font("Raleway", Font.BOLD, 18));
        mritl.setBounds(100, 340,200,30);
        add(mritl);
        //create buttons for marital status
        married = new JRadioButton("Married");
        married.setBounds(300, 340,95,30);
        add(married);
        Single = new JRadioButton("Single");
        Single.setBounds(405, 340,95,30);
        add(Single);
        //group buttons
        ButtonGroup mritlgrp = new ButtonGroup();
        mritlgrp.add(married);
        mritlgrp.add(Single);
        
        JLabel address = new JLabel ("Address:");
        address.setFont(new Font("Raleway", Font.BOLD, 18));
        address.setBounds(100, 380,200,30);
        add(address);
        
        addresstex = new JTextField();
        addresstex.setFont(new Font("Raleway", Font.BOLD, 14));
        addresstex.setBounds(300, 380,400,30);
        add(addresstex);
        
        JLabel city = new JLabel ("City:");
        city.setFont(new Font("Raleway", Font.BOLD, 18));
        city.setBounds(100, 420,200,30);
        add(city);
        
        citytex = new JTextField();
        citytex.setFont(new Font("Raleway", Font.BOLD, 14));
        citytex.setBounds(300, 420,400,30);
        add(citytex);
        
        JLabel District = new JLabel ("District:");
        District.setFont(new Font("Raleway", Font.BOLD, 18));
        District.setBounds(100, 460,200,30);
        add(District);
        
        Districttex = new JTextField();
        Districttex.setFont(new Font("Raleway", Font.BOLD, 14));
        Districttex.setBounds(300, 460,400,30);
        add(Districttex);
        
        
        
        JLabel Postalcode = new JLabel ("Postal Code:");
        Postalcode.setFont(new Font("Raleway", Font.BOLD, 18));
        Postalcode.setBounds(100, 500,200,30);
        add(Postalcode);
        
        Postalcodetex = new JTextField();
        Postalcodetex.setFont(new Font("Raleway", Font.BOLD, 14));
        Postalcodetex.setBounds(300, 500,400,30);
        add(Postalcodetex);
        
        
        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620,600,80,30);
        next.addActionListener(this);
        add(next);
        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocationRelativeTo(null);
        setVisible (true);
    }
    
    
    //nametex,fathertex, emailtex, addresstex,citytex, Districttex, Postalcodetex
    @Override
    public void actionPerformed (ActionEvent ae){
        String formno = "" +random; // long
        String name = nametex.getText();  // setText
        String fname = fathertex.getText();
        String dob = ((JTextField) dobchooser.getDateEditor().getUiComponent()).getText();  //concatenation
        String gender = null;
        if (male.isSelected()){
            gender = "Male";
        } else if (female.isSelected()){
            gender = "Female";
        }
        else if (other.isSelected()){
            gender = "Other";
        }
        
        String email = emailtex.getText();
        
        String marital = null;
        if(Single.isSelected()){
            marital = "Single";
        }
        else if(married.isSelected()){
            marital = "Married";
        }
        
        String address = addresstex.getText();
        String city = citytex.getText();
        String district = Districttex.getText();
        String postalcode = Postalcodetex.getText();
        
        try {
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is Required");
            }
            else{
                Conn c = new Conn();
                
            String query ="INSERT INTO signup (formno, name, father_name, dob, gender, email, marital_status, address, city, district, postal_code) " +
    "VALUES ('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','" + district + "','" + postalcode + "')";

System.out.println("Query: " + query);

                c.s.executeUpdate(query);
                setVisible(false);
                new SignUpTwo(formno).setVisible(true);
            }
        } catch (Exception e){
            System.out.println (e);
        }
    }
    
    public static void main (String [] args){
        new SignUpOne();
    }
}
