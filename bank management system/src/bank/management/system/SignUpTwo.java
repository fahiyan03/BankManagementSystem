
package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class SignUpTwo extends JFrame implements ActionListener{
    
    JTextField tin,nid;
    JButton next;
    JRadioButton syes, sno, eyes,eno;
    JComboBox religion,category,income,occupation,education;
    String formno;
    
    SignUpTwo(String formno){
        setTitle("SIGNUP PAGE 2");
        this.formno = formno;
        setLayout(null); // setlayout null hole setbounds kaj kore, nahole kore na
        
        //setTitle("New Account Application Form -2");
        
        
        JLabel additionalDetails = new JLabel ("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 20));
        additionalDetails.setBounds(290, 80,400,30);
        add(additionalDetails);
        
        JLabel rligion = new JLabel ("Religion:");
        rligion.setFont(new Font("Raleway", Font.BOLD, 18));
        rligion.setBounds(100, 140,100,30);
        add(rligion);
        
        String valReligion []= {"Islam","Hindu","Buddho","Christian","Other"};
        religion = new JComboBox (valReligion);  //JCombobox is for dropdown box
        religion.setBounds(300, 140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
                
        
        JLabel categry = new JLabel ("Category:");
        categry.setFont(new Font("Raleway", Font.BOLD, 18));
        categry.setBounds(100, 180,200,30);
        add(categry);
        
        String valcatagory []= {"General","OBC","SC","ST","Other"};
        category = new JComboBox(valcatagory);  //JCombobox is for dropdown box        
        category.setBounds(300, 180,400,30);
        category.setBackground(Color.WHITE);
        add(category);
        
        JLabel incm = new JLabel ("Income:");
        incm.setFont(new Font("Raleway", Font.BOLD, 18));
        incm.setBounds(100, 220,200,30);
        add(incm);
        
        String valincome []= {"Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000"};
        income = new JComboBox(valincome);  //JCombobox is for dropdown box        
        income.setBounds(300, 220,400,30);
        income.setBackground(Color.WHITE);
        add(income);
        
        
        JLabel edu = new JLabel ("Educational");
        edu.setFont(new Font("Raleway", Font.BOLD, 18));
        edu.setBounds(100, 270,200,30);
        add(edu);

        JLabel qulificatn = new JLabel ("Qualification:");
        qulificatn.setFont(new Font("Raleway", Font.BOLD, 18));
        qulificatn.setBounds(100, 290,200,30);
        add(qulificatn);
        
        String educationValues []= {"Non-Graduation","Graduate","Post-Graduate","Doctrate","Others"};
        education = new JComboBox(educationValues);  //JCombobox is for dropdown box        
        education.setBounds(300, 280,400,30);
        education.setBackground(Color.WHITE);
        add(education);
        
        
        JLabel occu = new JLabel ("Occupation:");
        occu.setFont(new Font("Raleway", Font.BOLD, 18));
        occu.setBounds(100, 340,200,30);
        add(occu);
        
        String occupationalValues []= {"Salaried","Self-Employed","Business","Student","Retired"};
        occupation = new JComboBox(occupationalValues);  //JCombobox is for dropdown box        
        occupation.setBounds(300, 340,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
        
        
        JLabel tn_nmbr = new JLabel ("TIN number:");
        tn_nmbr.setFont(new Font("Raleway", Font.BOLD, 18));
        tn_nmbr.setBounds(100, 380,200,30);
        add(tn_nmbr);
        
        tin = new JTextField();
        tin.setFont(new Font("Raleway", Font.BOLD, 14));
        tin.setBounds(300, 380,400,30);
        add(tin);
        
        JLabel nid_nmbr = new JLabel ("NID Number:");
        nid_nmbr.setFont(new Font("Raleway", Font.BOLD, 18));
        nid_nmbr.setBounds(100, 420,200,30);
        add(nid_nmbr);
        
        nid = new JTextField();
        nid.setFont(new Font("Raleway", Font.BOLD, 14));
        nid.setBounds(300, 420,400,30);
        add(nid);
        
        JLabel snior_ctzn = new JLabel ("Senior Citizen:");
        snior_ctzn.setFont(new Font("Raleway", Font.BOLD, 18));
        snior_ctzn.setBounds(100, 460,200,30);
        add(snior_ctzn);
        
        syes = new JRadioButton("Yes");
        syes.setBounds(300,460,95,30);
        syes.setBackground(Color.white);
        add(syes);
        
        sno = new JRadioButton("No");
        sno.setBounds(405,460,95,30);
        sno.setBackground(Color.white);
        add(sno);
        
        ButtonGroup s_citizen = new ButtonGroup();
        s_citizen.add(syes);
        s_citizen.add(sno);
        
        
        JLabel accnts = new JLabel ("Existing Account:");
        accnts.setFont(new Font("Raleway", Font.BOLD, 18));
        accnts.setBounds(100, 500,200,30);
        add(accnts);
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300,500,95,30);
        eyes.setBackground(Color.white);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(405,500,95,30);
        eno.setBackground(Color.white);
        add(eno);
        
        ButtonGroup e_account = new ButtonGroup();
        e_account.add(eyes);
        e_account.add(eno);
        
        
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
    
    
    @Override
    public void actionPerformed (ActionEvent ae){
        String s_formno = this.formno;
        String s_religion = (String) religion.getSelectedItem();
        String s_category = (String) category.getSelectedItem();
        String s_income = (String) income.getSelectedItem();
        String s_education = (String) education.getSelectedItem();
        String s_occupation = (String) occupation.getSelectedItem();
        
        String seniorCitizen = null;
        if (syes.isSelected()){
            seniorCitizen = "Yes";
        } else if (sno.isSelected()){
            seniorCitizen = "No";
        }
        
        String existingaccount = null;
        if(eyes.isSelected()){
            existingaccount = "Yes";
        }
        else if(eno.isSelected()){
            existingaccount = "No";
        }
        
        String s_tin = tin.getText();
        String s_nid = nid.getText();
        
        try {
            if(s_nid.equals("")){
                JOptionPane.showMessageDialog(null, "NID is Required");
            }
            else{

                Conn c = new Conn();
                
String s_query =
    "INSERT INTO signuptwo (formno, s_religion, s_category, s_income, s_education, s_occupation, s_tin, s_nid, seniorCitizen, existingaccount) " +
    "VALUES ('" + s_formno + "','" + s_religion + "','" + s_category + "','" + s_income + "','" + s_education + "','" + s_occupation + "','" + s_tin + "','" + s_nid + "','" + seniorCitizen + "','" + existingaccount + "')";


            System.out.println(s_query);
            
                c.s.executeUpdate(s_query);
            //SignUp3 object
            setVisible (false);
            new SignUpThree(formno).setVisible(true);
        }
        }    
        catch (Exception e){
            System.out.println (e);
        }
    }
    
    public static void main (String [] args){
        new SignUpTwo("");
    }
}
