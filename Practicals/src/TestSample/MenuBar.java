package TestSample;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class MenuBar {

	public static void main(String[]a) {
		JFrame f = new JFrame("MenuBar");
		f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
		f.setSize(400,400);
		
		JMenuBar mb = new JMenuBar();
		
		JMenu file = new JMenu("File");
		JMenu edit = new JMenu("Edit");
		JMenu help = new JMenu("Help");
		
		JMenuItem newitem = new JMenuItem("New");
		JMenuItem open = new JMenuItem("Open");
		JMenuItem save = new JMenuItem("Save");
		JMenuItem exit = new JMenuItem("Exit");
		
		file.add(newitem);
		file.add(open);
		file.add(save);
		file.add(exit);
		
		JMenuItem cut =new JMenuItem("Cut");
		JMenuItem copy =new JMenuItem("Copy");
		JMenuItem paste =new JMenuItem("Paste");
		
		edit.add(cut);
		edit.add(copy);
		edit.add(paste);
		
		JMenuItem abt =new JMenuItem("About");
		
		help.add(abt);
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
				JOptionPane.showMessageDialog(f, "MenuBar Example");
			}
			
		});
		mb.add(file);
		mb.add(edit);
		mb.add(help);
		
		f.setJMenuBar(mb);
		f.setVisible(true);
		
	}
}
