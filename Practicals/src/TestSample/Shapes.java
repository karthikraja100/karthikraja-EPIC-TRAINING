package TestSample;
import javax.swing.*;
import java.awt.*;
public class Shapes extends JPanel {	
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		setBackground(Color.WHITE);
		g.setColor(Color.RED);
		g.fillRect(50, 50, 150, 100);
		g.fillOval(250, 50, 150, 100);
		g.fillOval(300, 250, 100, 100);
		g.drawLine(50, 200, 400, 200);
		int[]x = {100,150,50};
		int[]y = {300,400,400};
		g.fillPolygon(x, y, 3);
		g.fillRoundRect(50, 450, 200, 100, 50, 50);
		
		
	}
		public static void main(String[]a) {
		JFrame frame = new JFrame("Shape Drawer"); 
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
		frame.setSize(500, 600);
		Shapes s=new Shapes();
		frame.add(s);
		frame.setVisible(true);
	}

}
