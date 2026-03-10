package T_ms;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.border.*;
import javax.xml.transform.Result;
import java.sql.*;



public class Login extends JFrame implements ActionListener {
	
	JButton login ,signup,Fpassword;
	JTextField tfusername,tfpassword;
	
	Login(){
		setSize(1000,600);
		setLocation(400,250);
		setLayout(null);
		
		getContentPane().setBackground(Color.black);
		
		
		JPanel p1 = new JPanel();
		p1.setBackground(new Color(  149, 69, 53));
		p1.setBounds(0, 0, 300, 600);
		
		add(p1);
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons-20260216T145222Z-1-001/icons/login.png"));
		Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(50,120,200,200);
		p1.setLayout(null);
		p1.add(image);
		
		
		JPanel p2 = new JPanel();
		p2.setLayout(null);
		p2.setBounds(300,30,650,500);
		add(p2);
		
		//username
		JLabel username = new JLabel("Username");
		username.setBounds(60,40,120,60);
		username.setFont(new Font("SAN SERIF",Font.PLAIN,20));
		p2.add(username);
		
		tfusername = new JTextField();
		tfusername.setBounds(240,50,250,40);
		tfusername.setBorder(BorderFactory.createEmptyBorder());
		p2.add(tfusername);
		
		//password
		JLabel password = new JLabel("Password");
		password.setBounds(60,160,120,60);
		password.setFont(new Font("SAN SERIF",Font.PLAIN,20));
		p2.add(password);
		
		tfpassword = new JTextField();
		tfpassword.setBounds(240,170,250,40);
		tfpassword.setBorder(BorderFactory.createEmptyBorder());
		p2.add(tfpassword);
		
		
		//buttons
		login = new JButton("Login");
		login.setBounds(235,260,120,30);
		login.setBackground(new Color(133,193,233));
		login.setForeground(Color.white);
		login.setBorder(new LineBorder(new Color(133,193,233)));
		login.addActionListener(this);
		p2.add(login);
		
		signup = new JButton("Signup");
		signup.setBounds(385,260,120,30);
		signup.setBackground(new Color(133,193,233));
		signup.setForeground(Color.white);
		signup.setBorder(new LineBorder(new Color(133,193,233)));
		signup.addActionListener(this);
		p2.add(signup);
		
		Fpassword = new JButton("forget password?");
		Fpassword.setBounds(315,300,120,30);
		Fpassword.setBackground(new Color(133,193,233));
		Fpassword.setForeground(Color.white);
		Fpassword.setBorder(BorderFactory.createEmptyBorder());
		Fpassword.addActionListener(this);
		p2.add(Fpassword);
		
		
		JLabel text = new JLabel("Trouble login in...");
		text.setForeground(Color.red);
		text.setBounds(450,305,150,20);
		p2.add(text);
		
		
		
		
		setVisible(true);
		
	}
	
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == login) {
			
			try {
				String username = tfusername.getText();
				String password = tfpassword.getText();
				
				String query = "select * from account Where username = '"+username+"' AND password = '"+password+"'";
				conn c = new conn();
				ResultSet rs = c.s.executeQuery(query);
				
				if(rs.next()) {
					setVisible(false);
					new Loading(username);
				}else {
					JOptionPane.showMessageDialog(null,"Incorrect username or password");
				}
				
				
				}catch(Exception e) {
				e.printStackTrace();
			}
			
		}else if (ae.getSource() == signup) {
			setVisible(false);
			new Signup();
		}else {
			setVisible(false);
			new ForgetPassword();
		}
	}
	
	
	

	public static void main(String[] args) {
		
		Login l = new Login();
		
		

	}

}
