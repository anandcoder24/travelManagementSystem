package T_ms;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;





public class ForgetPassword extends JFrame implements ActionListener{
	
	JTextField tfusername,tfname,tfscQuestion,tfscAnswer,tfpassword;
	JButton search,retrieve,back;
	
	ForgetPassword(){
		setBounds(350,200,850,500);
		getContentPane().setBackground(Color.white);
		setLayout(null);
		
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons-20260216T145222Z-1-001/icons/forgotpassword.jpg"));
		Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		image.setBounds(580,70,200,200);
		add(image);
		
		
		JPanel p1 = new JPanel();
		p1.setLayout(null);
		p1.setBounds(30,30,500,370);
		add(p1);
		
		
		JLabel lblusername = new JLabel("Username");
		lblusername.setBounds(30,30,100,30);
		lblusername.setFont(new Font("tahoma",Font.BOLD,14));
		p1.add(lblusername);
		
		tfusername = new JTextField();
		tfusername.setBounds(220,30,150,30);
		tfusername.setBorder(BorderFactory.createEmptyBorder());
		p1.add(tfusername);
		
		search = new JButton("Search");
		search.setBounds(390,30,90,30);
		search.setBackground(Color.gray);
		search.setForeground(Color.white);
		search.addActionListener(this);
		p1.add(search);
		
		
		JLabel name = new JLabel("Name");
		name.setBounds(30,90,100,30);
		name.setFont(new Font("tahoma",Font.BOLD,14));
		p1.add(name);
		
		tfname = new JTextField();
		tfname.setBounds(220,90,150,30);
		tfname.setBorder(BorderFactory.createEmptyBorder());
		p1.add(tfname);
		
		JLabel scQuestion = new JLabel("Security Question");
		scQuestion.setBounds(30,150,180,30);
		scQuestion.setFont(new Font("tahoma",Font.BOLD,14));
		p1.add(scQuestion);
		
		tfscQuestion = new JTextField();
		tfscQuestion.setBounds(220,150,150,30);
		tfscQuestion.setBorder(BorderFactory.createEmptyBorder());
		p1.add(tfscQuestion);
		
		JLabel scAnswer = new JLabel("Answer");
		scAnswer.setBounds(30,210,180,30);
		scAnswer.setFont(new Font("tahoma",Font.BOLD,14));
		p1.add(scAnswer);
		
		tfscAnswer = new JTextField();
		tfscAnswer.setBounds(220,210,150,30);
		tfscAnswer.setBorder(BorderFactory.createEmptyBorder());
		p1.add(tfscAnswer);
		
		retrieve = new JButton("Retrieve");
		retrieve.setBounds(390,210,90,30);
		retrieve.setBackground(Color.gray);
		retrieve.setForeground(Color.white);
		retrieve.addActionListener(this);
		p1.add(retrieve);
		
		
		JLabel lblpassword = new JLabel("Password");
		lblpassword.setBounds(30,270,180,30);
		lblpassword.setFont(new Font("tahoma",Font.BOLD,14));
		p1.add(lblpassword);
		
		tfpassword = new JTextField();
		tfpassword.setBounds(220,270,150,30);
		tfpassword.setBorder(BorderFactory.createEmptyBorder());
		p1.add(tfpassword);
		
		back = new JButton("Back");
		back.setBounds(250,320,90,30);
		back.setBackground(Color.gray);
		back.setForeground(Color.white);
		back.addActionListener(this);
		p1.add(back);
		
		
		
		
		
		
		setVisible(true);
	}
	
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == search) {
			try {
				String query = "select * From account Where username = '" + tfusername.getText() +"'" ;
				conn c = new conn();
				ResultSet rs = c.s.executeQuery(query);
				while(rs.next()) {
					tfname.setText(rs.getString("name"));
					tfscQuestion.setText(rs.getString("security"));
				}
				
			}catch(Exception e){
				e.printStackTrace();
			}
			
		}else if (ae.getSource() == retrieve) {
			try {
				String query = "select * From account Where answer = '" + tfscAnswer.getText() +"' AND username = '" + tfusername.getText()  + "'" ;
				conn c = new conn();
				ResultSet rs = c.s.executeQuery(query);
				while(rs.next()) {
					tfpassword.setText(rs.getString("password"));
					
				}
				
			}catch(Exception e){
				e.printStackTrace();
			}
			
			
		}else {
			setVisible(false);
			new Login();
		}
	}
	
	
	
	
	public static void main(String[] args) {
		new ForgetPassword();
	}
}
