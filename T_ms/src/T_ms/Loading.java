package T_ms;

import java.awt.Color;
import java.awt.Font;

import javax.swing.*;



public class Loading extends JFrame implements Runnable{
		
		Thread t;
		JProgressBar bar;
		String username;
		
		
		public void run() {
			try {
				for(int i = 1; i<=101; i++) {
					int max = bar.getMaximum();
					int value = bar.getValue();
					
					if(value<max) { //101<100
						bar.setValue(bar.getValue() + 1);
					}else {
						setVisible(false);
					}
					
					Thread.sleep(50);
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
		
		
	
		Loading(String username){
			this.username = username;
			
			t = new Thread(this);
			
			setBounds(500,300,850,450);
			getContentPane().setBackground(Color.white);
			setLayout(null);	
			
			JLabel text = new JLabel("Travel and Tourism Application");
			text.setBounds(180,40,600,40);
			text.setForeground(Color.blue);
			text.setFont(new Font("railway",Font.BOLD,35));
			add(text);
			
			bar = new JProgressBar();
			bar.setBounds(180,140,500,40);
			bar.setStringPainted(true);
			add(bar);
			
			JLabel Loading = new JLabel("Please wait...");
			Loading.setBounds(380,180,180,40);
			Loading.setForeground(Color.blue);
			Loading.setFont(new Font("railway",Font.BOLD,20));
			add(Loading);
			
			JLabel lblusername = new JLabel("Welcome " + username);
			lblusername.setBounds(40,300,600,40);
			lblusername.setForeground(Color.red);
			lblusername.setFont(new Font("railway",Font.BOLD,20));
			add(lblusername);
			
			
			t.start();
			setVisible(true);
			
		}
		
		
		public static void main(String[] args) {
			new Loading("");
		}
		
}
