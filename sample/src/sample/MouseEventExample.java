package sample;

import javax.swing.*;
import java.awt.event.*;
public class MouseEventExample extends JFrame implements MouseListener {
	private JLabel l;
	public MouseEventExample() {
		setTitle("sampletest");
		setSize(300,400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(null);
		
		l=new JLabel("abcd");
		l.setBounds(100, 100, 200, 50);
		add(l);
		
		addMouseListener(this);
		setVisible(true);
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		l.setText("mouseClicked at"+e.getX()+","+e.getY());
		
	}
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		l.setText("mouse pressed at"+e.getX()+","+e.getY());
		
	}
	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		l.setText("mouse released at"+e.getX()+","+e.getY());
		
	}
	@Override
	public void mouseEntered(MouseEvent e) {
		l.setText("mouse entered ");
		
	}
	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		l.setText("mouse exited ");
		
	}
	public static void main(String args[]) {
		new MouseEventExample();
	}
	
}
