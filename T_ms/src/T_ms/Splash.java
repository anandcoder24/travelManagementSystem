package T_ms;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.*;

public class Splash extends JFrame implements Runnable {

	Thread threads;
	
	Splash(){
//		setSize(1200,600);
//		
//		setLocation(400,200);
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons-20260216T145222Z-1-001/icons/splash.jpg"));
		Image i2 = i1.getImage().getScaledInstance(1200, 600, Image.SCALE_DEFAULT);
		
		ImageIcon i3 = new ImageIcon(i2);
		JLabel image = new JLabel(i3);
		add(image);
		
		
		
		
		
		
		
		
		
		
		setVisible(true);
		
		threads = new Thread(this);
		threads.start();
		}
	
	 
	
	public void run() {
		try {Thread.sleep(7000);
		setVisible(false);
		}catch(Exception e){}	
		}
	
	
	
	public static void main(String[] args) {
		
		
		
		
		Splash frame = new Splash();
		
		int x = 1;
		int y = 1;
		for(int i=1;i<=210; x+=5,y+=2, i++) {
			frame.setLocation(650-(x/3),400-(i/2));
			frame.setSize(x+i,y+i);
		
		
		
			
		
		
		
		
		
		
		
		
		
		
		}
		
	}
}
