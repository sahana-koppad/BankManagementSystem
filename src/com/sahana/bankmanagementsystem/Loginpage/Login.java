package com.sahana.bankmanagementsystem.Loginpage;
// with the help of swing we can create a desktop based applications

import javax.swing.*; //javax(extended package)
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener{
    // JFrame is a class of swing

    JButton login,Signup,Clear;
    JTextField cardTextField;
    JPasswordField PinTextField;
    //globally defined so can access every where
          Login(){
              setTitle("Automated teller machine");
              setLayout(null);
              ImageIcon il=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
              Image i2=il.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
              ImageIcon i3=new ImageIcon(i2);
              JLabel label=new JLabel(i3);
              label.setBounds(70,10,100,100);
              add(label);

              JLabel text=new JLabel("Welcome To ATM");
              text.setFont(new Font("osward",Font.BOLD,38));
              text.setBounds(200,40,400,40);
              add(text);

              JLabel Cardno=new JLabel("Card No:");
              Cardno.setFont(new Font("Raleway",Font.BOLD,28));
              Cardno.setBounds(120,150,150,30);
              add(Cardno);

               cardTextField=new JTextField();
              cardTextField.setBounds(300,150,230,30);
              cardTextField.setFont(new Font("Arial",Font.BOLD,14));
              add(cardTextField);

              JLabel Pin=new JLabel("Pin:");
              Pin.setFont(new Font("Raleway",Font.BOLD,28));
              Pin.setBounds(120,220,250,40);
              add(Pin);

              PinTextField=new JPasswordField();
               PinTextField.setBounds(300,220,230,30);
              PinTextField.setFont(new Font("Arial",Font.BOLD,14));
              add(PinTextField);

                login=new JButton("SIGN IN");
               login.setBounds(300,300,100,30);
               login.setBackground(Color.BLACK);
               login.setForeground(Color.WHITE);
               login.addActionListener(this);
               add(login);

               Clear=new JButton("CLEAR");
              Clear.setBounds(430,300,100,30);
              Clear.setBackground(Color.BLACK);
              Clear.setForeground(Color.WHITE);
              Clear.addActionListener(this);
              add(Clear);


               Signup=new JButton("SIGN UP");
              Signup.setBounds(300,350,230,30);
              Signup.setBackground(Color.BLACK);
              Signup.setForeground(Color.WHITE);
              Signup.addActionListener(this);
              add(Signup);

               getContentPane().setBackground(Color.white);
              setSize(800,480); // set size:frame ke dimensions define
              setVisible(true);//frame will be visible
              setLocation(350,200);
          }
    public void actionPerformed(ActionEvent e){
              if(e.getSource()==Clear){
                  cardTextField.setText("");
                  PinTextField.setText("");

              }
              else if (e.getSource()==login) {
              }
              else if (e.getSource()==Signup) {

              }

    }

    public static void main(String[] args) {
        new Login();
    }
}
