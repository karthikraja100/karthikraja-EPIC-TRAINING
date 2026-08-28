package sample;
import java.awt.event.*;
import javax.swing.*;

public class MenuBar {
	public static void main(String []a) {
		JFrame f = new JFrame("Sample");
		f.setSize(400,300);
		f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
		
		JMenuBar mb =new JMenuBar();
		JMenu file = new JMenu("File");
		JMenuItem New = new JMenuItem("New");
		JMenuItem open = new JMenuItem("Open");
		JMenuItem exit = new JMenuItem("Exit");
		
		
		JMenu edit = new JMenu("Edit");
		JMenuItem cut = new JMenuItem("Cut");
		JMenuItem copy = new JMenuItem("Copy");
		JMenuItem paste = new JMenuItem("Paste");
		
		JMenu help = new JMenu("Help");
		JMenuItem abt = new JMenuItem("About");
		file.add(New);
		file.add(open);
		file.add(exit);
		
		edit.add(cut);
		edit.add(copy);
		edit.add(paste);
		
		help.add(abt);
		
		mb.add(file);
		mb.add(edit);
		mb.add(help);
		
		exit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.exit(0);
			}
			
			
			
		});
		
		abt.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				JOptionPane.showMessageDialog(f, "hello");
			}
		
		});
		f.setJMenuBar(mb);
		f.setVisible(true);
	}

}
