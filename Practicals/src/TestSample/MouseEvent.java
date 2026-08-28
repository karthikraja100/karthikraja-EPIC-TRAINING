package TestSample;
import javax.swing.*;
import java.awt.event.*;

public class MouseEvent extends JFrame implements MouseListener {
	private JLabel label;
	public MouseEvent() {
		
		setTitle("Sample");
		setSize(400,300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		
		label =new JLabel("Performed a Mouse Action");
		label.setBounds(100, 100, 200, 50);
		
		add(label);
		addMouseListener(this);
		setVisible(true);
	}
	@Override
	public void mouseClicked(java.awt.event.MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("MouseClicked at"+e.getX()+","+e.getY());
	}

	@Override
	public void mousePressed(java.awt.event.MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("MousePressed at"+e.getX()+","+e.getY());
	}

	@Override
	public void mouseReleased(java.awt.event.MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("MouseReleased at"+e.getX()+","+e.getY());
		
	}

	@Override
	public void mouseEntered(java.awt.event.MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse Entered");
	}

	@Override
	public void mouseExited(java.awt.event.MouseEvent e) {
		// TODO Auto-generated method stub
		label.setText("Mouse Exited");
	}
	
	public static void main (String[]a) {
		new MouseEvent();
	}

}
