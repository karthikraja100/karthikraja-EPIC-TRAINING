package TestSample;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Frames {
	public static void main(String[]a) {
		JFrame f = new JFrame("PersonalDetails");
		f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
		f.setSize(400,300);
		f.setLayout(new GridLayout(5,2,10,10));
		
		JLabel namelabel = new JLabel("Name:");
		JLabel streetlabel = new JLabel("Street:");
		JLabel citylabel = new JLabel("City:");
		JLabel pincodelabel = new JLabel("Pincode:");
		
		JTextField name = new JTextField();
		JTextField street = new JTextField();
		JTextField city = new JTextField();
		JTextField pincode = new JTextField();
		
		JButton btn=new JButton("My Details");
		
		btn.addActionListener(new ActionListener() {

			@Override	public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				name.setText("karthi");
				street.setText("123 ELM st");
				city.setText("SpringField");
				pincode.setText("641028");
			}
		});
		f.add(namelabel);
		f.add(name);
		f.add(streetlabel);
		f.add(street);
		f.add(citylabel);
		f.add(city);
		f.add(pincodelabel);
		f.add(pincode);
		f.add(btn);
		f.setVisible(true);
	}
}
