package T_ms;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Signup extends JFrame implements ActionListener{
	
	
	JButton create,back;
	JTextField tfname,tfusername,tfpassword,tfanswer;
	Choice security;
	
	Signup(){
			setBounds(350,200,900,500);
			getContentPane().setBackground(Color.white);
			setLayout(null);
			
			JPanel p1 = new JPanel();
			p1.setBackground(new Color(133,193,233));
			p1.setBounds(0,0,400,500);
			p1.setLayout(null);
			add(p1);
			
			
			JLabel lblusername = new JLabel("Username");
			lblusername.setFont(new Font("tahoma",Font.BOLD,14));
			lblusername.setBounds(15,20,125,25);
			p1.add(lblusername);
			
			
			tfusername = new JTextField();
			tfusername.setBounds(190,20,180,20);
			tfusername.setBorder(BorderFactory.createEmptyBorder());
			p1.add(tfusername);
			
			
			JLabel lblname = new JLabel("Name");
			lblname.setFont(new Font("tahoma",Font.BOLD,14));
			lblname.setBounds(15,60,125,25);
			p1.add(lblname);
			
			
			tfname = new JTextField();
			tfname.setBounds(190,60,180,20);
			tfname.setBorder(BorderFactory.createEmptyBorder());
			p1.add(tfname);
			
			JLabel lblpassword = new JLabel("Password");
			lblpassword.setFont(new Font("tahoma",Font.BOLD,14));
			lblpassword.setBounds(15,100,125,25);
			p1.add(lblpassword);
			
			
			tfpassword = new JTextField();
			tfpassword.setBounds(190,100,180,20);
			tfpassword.setBorder(BorderFactory.createEmptyBorder());
			p1.add(tfpassword);
			
			
			JLabel lblSecurity = new JLabel("Security Question");
			lblSecurity.setBounds(15,140,125,25);
			lblSecurity.setFont(new Font("Tahoma",Font.BOLD,14));
			p1.add(lblSecurity);
			
			
			security = new Choice();
			security.add("fav char from marvel");
			security.add("your fav dish");
			security.add("your fav festival");
			security.setBounds(190,140,185,25);
			p1.add(security);
			
			
			JLabel lblanswer = new JLabel("Answer:");
			lblanswer.setFont(new Font("tahoma",Font.BOLD,14));
			lblanswer.setBounds(15,175,120,25);
			p1.add(lblanswer);
			
			
			tfanswer = new JTextField();
			tfanswer.setBounds(190,185,180,20);
			tfanswer.setBorder(BorderFactory.createEmptyBorder());
			p1.add(tfanswer);
			
			
			create = new JButton("Create");
			create.setBackground(Color.white);
			create.setForeground(new Color(133,193,233));
			create.setBounds(50,240,100,30);
			create.addActionListener(this);
			p1.add(create);
			
			back = new JButton("Back");
			back.setBackground(Color.white);
			back.setForeground(new Color(133,193,233));
			back.addActionListener(this);
			back.setBounds(190,240,100,30);
			p1.add(back);
			
			
			ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons-20260216T145222Z-1-001/icons/login.png"));
			Image i2 = i1.getImage().getScaledInstance(200, 200,Image.SCALE_DEFAULT);
			ImageIcon i3 = new ImageIcon(i2);
			JLabel image = new JLabel(i3);
			image.setBounds(550,50,200,200);
			add(image);
			
//			ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons-20260216T145222Z-1-001/icons/travellogo.png"));
//			Image i5 = i4.getImage().getScaledInstance(200, 200,Image.SCALE_DEFAULT);
//			ImageIcon i6 = new ImageIcon(i5);
//			JLabel image2 = new JLabel(i3);
//			image2.setBounds(550,300,200,200);
//			add(image2);
			
			
			
						
			
			
			
			
			setVisible(true);
	}
	
	
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == create) {
			String username = tfusername.getText();
			String name = tfname.getText();
			String password = tfpassword.getText();
			String dropdown = security.getSelectedItem();
			String answer = tfanswer.getText();
			
			String query = "Insert into account values('"+username+"','"+name+"','"+password+"','"+dropdown+"','"+answer+"')";
			try {
				conn c = new conn();
				c.s.executeUpdate(query);
				
				JOptionPane.showMessageDialog(null, "Account created Succesfully");
				setVisible(true);
				new Login();
				
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			
			
		}else if (ae.getSource() == back) {
			setVisible(false);
			new Login();
		}
	}

	
	
	
	public static void main(String[] args) {
		new Signup();
	}
}
