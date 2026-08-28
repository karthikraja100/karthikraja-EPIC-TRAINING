package TestSample;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UserDetails {
	public static void main(String[]a) {
		JFrame f = new JFrame("UserDetails");
		f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
		f.setSize(400,300);
		f.setLayout(new GridLayout(5,2,10,10));
		
		JLabel namelabel = new JLabel("Name :");
		JTextField name = new JTextField();
		
		JLabel agelabel = new JLabel("Age :");
		JTextField age = new JTextField();
		
		JLabel qualificationlabel = new JLabel("Qualification :");
		JTextField qualification = new JTextField();
		
		JLabel addrlabel = new JLabel("Address :");
		JTextArea addfield = new JTextArea(5,5);
	
		
		f.add(namelabel);
		f.add(name);
		f.add(agelabel);
		f.add(age);
		f.add(qualificationlabel);
		f.add(qualification);
		f.add(addrlabel);
		
		JScrollPane sp = new JScrollPane(addfield);
		f.add(sp);
		JButton btn = new JButton("Submit");
		f.add(new JLabel());
		f.add(btn);
		f.setVisible(true);
		
	}
  }
